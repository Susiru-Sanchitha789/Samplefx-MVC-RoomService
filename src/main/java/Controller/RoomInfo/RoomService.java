package Controller.RoomInfo;

import javafx.collections.ObservableList;
import model.dto.RoomInfoDTO;

import java.sql.SQLException;

public interface RoomService {

    public void AddButtonAction(String roomid,String type,Double pernight,Integer maxguest,Boolean availibility,String description,Integer floor) throws SQLException;

    public void UpdateButtonAction(String type,Double pernight,Integer maxguest,Boolean availibility,String description,Integer floor,String roomid) throws SQLException;

    public void DeleteButtonAction(String value) throws SQLException;

    public ObservableList<RoomInfoDTO> getAllRoomDetails() throws SQLException;
}
