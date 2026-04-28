public class MovieController {
    @FXML private ComboBox<String> genreCombo;
    @FXML private TextField movieNameField;
    @FXML private ComboBox<String> registeredMovieCombo;

    // Mock database: Genre -> List of Movies
    private Map<String, ObservableList<String>> movieData = new HashMap<>();

    @FXML
    public void initialize() {
        genreCombo.getItems().addAll("Action", "Comedy", "Drama");
    }

    @FXML
    void handleGenreSelection() {
        String selectedGenre = genreCombo.getValue();
        registeredMovieCombo.setItems(movieData.getOrDefault(selectedGenre, FXCollections.observableArrayList()));
    }

    @FXML
    void handleSaveMovie() {
        String genre = genreCombo.getValue();
        String name = movieNameField.getText();
        if (genre != null && !name.isEmpty()) {
            movieData.computeIfAbsent(genre, k -> FXCollections.observableArrayList()).add(name);
            handleGenreSelection(); // Refresh the registered list
            movieNameField.clear();
        }
    }
}
