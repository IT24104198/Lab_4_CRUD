package app;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentFormController {

    @FXML private TextField txtID;
    @FXML private TextField txtName;
    @FXML private TextField txtAge;
    @FXML private TextField txtGPA;
    @FXML private TextField txtAddress;

    @FXML
    private void onInsert() {
        try {
            Student s = readForm();
            StudentDAO.insert(s);
            showInfo("Inserted successfully.");
            clearForm();
        } catch (Exception e) {
            showError("Insert failed: " + e.getMessage());
        }
    }

    @FXML
    private void onUpdate() {
        try {
            Student s = readForm();
            StudentDAO.update(s);
            showInfo("Updated successfully.");
            clearForm();
        } catch (Exception e) {
            showError("Update failed: " + e.getMessage());
        }
    }

    @FXML
    private void onDelete() {
        try {
            int id = Integer.parseInt(txtID.getText().trim());
            StudentDAO.delete(id);
            showInfo("Deleted successfully.");
            //onLoad();
            clearForm();
        } catch (Exception e) {
            showError("Delete failed: " + e.getMessage());
        }
    }

    @FXML
    private void onClear() { clearForm(); }

    private Student readForm() {
        int id = Integer.parseInt(txtID.getText().trim());
        String name = txtName.getText().trim();
        int age = Integer.parseInt(txtAge.getText().trim());
        double gpa = Double.parseDouble(txtGPA.getText().trim());
        String address = txtAddress.getText().trim();
        return new Student(id, name, age, gpa, address);
    }

    private void clearForm() {
        txtID.clear();
        txtName.clear();
        txtAge.clear();
        txtGPA.clear();
        txtAddress.clear();
    }

    private void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setHeaderText("Operation failed");
        a.showAndWait();
    }
}
