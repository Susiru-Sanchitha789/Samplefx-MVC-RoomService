package Controller.RoomInfo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.dto.RoomInfoDTO;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class RoominfoFromController implements Initializable {

    ObservableList<RoomInfoDTO>roomInfoDTOS=FXCollections.observableArrayList();
    RoomService roomService=new RoominfoController();

    @FXML
    private RadioButton AvailableRadiobtn;

    @FXML
    private TableColumn<?, ?> AvailibilityCollum;

    @FXML
    private TableColumn<?, ?> DescripCollum;

    @FXML
    private TextField DescriptionText;

    @FXML
    private TableColumn<?, ?> FloorCollum;

    @FXML
    private ComboBox<Integer> FloorCombo;

    @FXML
    private ComboBox<Integer> MaxGuestsCombo;

    @FXML
    private TableColumn<?, ?> MaxguestsCollum;

    @FXML
    private TextField PerNightText;

    @FXML
    private TableColumn<?, ?> PernightCollum;

    @FXML
    private TextField RoomIdText;

    @FXML
    private TableColumn<?, ?> RoomidCollum;

    @FXML
    private TableView<RoomInfoDTO> TableView;

    @FXML
    private TableColumn<?, ?> TypeCollum;

    @FXML
    private ComboBox<String> TypeCombo;

    @FXML
    private RadioButton UnavailableRadioBtn;


    @FXML
    void BtnReloadtableOnAction(ActionEvent event) {
        roomInfoDTOS.clear();
        Databaseloader();
    }
    @FXML
    void BtnAddOnAction(ActionEvent event) {

         roomInfoDTOS.clear();

         String roomid=RoomIdText.getText();
         String type=TypeCombo.getValue();
         Double pernight= Double.valueOf(PerNightText.getText());
         Integer maxguest=MaxGuestsCombo.getValue();
         Boolean availibility=Value;
         String description=DescriptionText.getText();
         Integer floor=FloorCombo.getValue();

        try {

            roomService.AddButtonAction(roomid,type,pernight,maxguest,availibility,description,floor);
            Databaseloader();
            clearFieald();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @FXML
    void BtnClearOnAction(ActionEvent event) {

        clearFieald();
    }

    @FXML
    void BtnDeleteOnAction(ActionEvent event) {

        roomInfoDTOS.clear();
        try {
            String value=RoomIdText.getText();

            roomService.DeleteButtonAction(value);
            Databaseloader();
            clearFieald();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
    @FXML
    void BtnUpdateOnAction(ActionEvent event) {

        roomInfoDTOS.clear();

        String roomid=RoomIdText.getText();
        String type=TypeCombo.getValue();
        Double pernight= Double.valueOf(PerNightText.getText());
        Integer maxguest=MaxGuestsCombo.getValue();
        Boolean availibility=Value;
        String description=DescriptionText.getText();
        Integer floor=FloorCombo.getValue();

        try {

            roomService.UpdateButtonAction(type,pernight,maxguest,availibility,description,floor,roomid);
            Databaseloader();
            clearFieald();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    private Boolean Value;
    @FXML
    void BtnRadiobuttonSelect(ActionEvent event) {
        Value=IsSelectBtn();
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        RoomidCollum.setCellValueFactory(new PropertyValueFactory<>("RoomId"));
        TypeCollum.setCellValueFactory(new PropertyValueFactory<>("Type"));
        PernightCollum.setCellValueFactory(new PropertyValueFactory<>("PriseperNight"));
        MaxguestsCollum.setCellValueFactory(new PropertyValueFactory<>("MaxGuests"));
        AvailibilityCollum.setCellValueFactory(new PropertyValueFactory<>("Availibility"));
        DescripCollum.setCellValueFactory(new PropertyValueFactory<>("Description"));
        FloorCollum.setCellValueFactory(new PropertyValueFactory<>("Floor"));

        TableView.setItems(roomInfoDTOS);

        Databaseloader();

        ObservableList<String> roominfoType=FXCollections.observableArrayList("Single","Double","Deluxe","Suite","Family","Economy","Executive","Penthouse");
        TypeCombo.setItems(roominfoType);

        ObservableList<Integer> roominfofloor=FXCollections.observableArrayList(1,2,3,4,5,6,7,8,9,10);
        FloorCombo.setItems(roominfofloor);

        ObservableList<Integer> roominfomaxguests=FXCollections.observableArrayList(1,2,3,4,5,6,7);
        MaxGuestsCombo.setItems(roominfomaxguests);

        ToggleGroup availibilityGroup=new ToggleGroup();
        AvailableRadiobtn.setToggleGroup(availibilityGroup);
        UnavailableRadioBtn.setToggleGroup(availibilityGroup);

        TableView.getSelectionModel().selectedItemProperty().addListener((observable,oldValue,newValue) ->{
                 if(newValue != null){
                     RoomIdText.setText(newValue.getRoomId());
                     TypeCombo.setValue(newValue.getType());
                     PerNightText.setText(String.valueOf(newValue.getPriseperNight()));
                     MaxGuestsCombo.setValue(newValue.getMaxGuests());
                     String Value= String.valueOf(newValue.getAvailibility());
                     if(Value.equalsIgnoreCase("true")){
                         AvailableRadiobtn.setSelected(true);
                     }else{
                         UnavailableRadioBtn.setSelected(true);
                     }

                     FloorCombo.setValue(newValue.getFloor());
                     DescriptionText.setText(newValue.getDescription());

                  }

             }
        );


    }

    private void Databaseloader (){

        try {

            ObservableList<RoomInfoDTO> list = roomService.getAllRoomDetails();
            roomInfoDTOS.addAll(list);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    private boolean IsSelectBtn(){
        if(AvailableRadiobtn.isSelected()){
            return true;
        }else{
            return false;
        }

    }
    private void clearFieald(){
        RoomIdText.clear();
        DescriptionText.clear();
        PerNightText.clear();
        MaxGuestsCombo.setValue(null);
        TypeCombo.setValue(null);
        FloorCombo.setValue(null);
        AvailableRadiobtn.setSelected(false);
        UnavailableRadioBtn.setSelected(false);

    }



}
