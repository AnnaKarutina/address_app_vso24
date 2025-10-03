module ch.makery.address {
    requires javafx.controls;
    requires javafx.fxml;
    // piltide kasutamiseks
    requires javafx.graphics;

    // Anna FXML-le peegeldusligipääs kontrolleritele
    opens ch.makery.address.view to javafx.fxml;

    // Kui sul on JavaFX Properties mudelis (TableView jms), ava ka mudel javafx.base’ile
    opens ch.makery.address.model to javafx.base;

    exports ch.makery.address;
}