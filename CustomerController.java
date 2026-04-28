public class CustomerController {
    @FXML private TextField custName, custPhone, custEmail;
    @FXML private ComboBox<String> registeredCustCombo;

    private ObservableList<String> customerList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        registeredCustCombo.setItems(customerList);
    }

    @FXML
    void handleSaveCustomer() {
        String info = custName.getText() + " (" + custPhone.getText() + ")";
        if (!custName.getText().isEmpty()) {
            customerList.add(info);
            custName.clear(); custPhone.clear(); custEmail.clear();
        }
    }

    @FXML
    void handleRemoveCustomer() {
        String selected = registeredCustCombo.getSelectionModel().getSelectedItem();
        if (selected != null) customerList.remove(selected);
    }
}
