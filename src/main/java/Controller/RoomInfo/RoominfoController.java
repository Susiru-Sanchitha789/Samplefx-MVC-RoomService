package Controller.RoomInfo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.RoomInfoDTO;

import java.sql.*;

public class RoominfoController implements RoomService {
    @Override
    public void AddButtonAction(String roomid,String type,Double pernight,Integer maxguest,Boolean availibility,String description,Integer floor) throws SQLException {

        Connection connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_reservation_system","root","12345");
        String Sql="INSERT INTO rooms VALUES(?,?,?,?,?,?,?)";
        PreparedStatement preparedStatement=connection.prepareStatement(Sql);

        preparedStatement.setObject(1,roomid);
        preparedStatement.setObject(2,type);
        preparedStatement.setObject(3,pernight);
        preparedStatement.setObject(4,maxguest);
        preparedStatement.setObject(5,availibility);
        preparedStatement.setObject(6,description);
        preparedStatement.setObject(7,floor);

        preparedStatement.execute();
    }
    @Override
    public void UpdateButtonAction(String type,Double pernight,Integer maxguest,Boolean availibility,String description,Integer floor,String roomid) throws SQLException {

        Connection connectdatabase=DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_reservation_system","root","12345");
        String Sqldata="UPDATE rooms SET type = ?,price_per_night = ?,max_guests = ?,availability = ?,description = ?,floor = ? WHERE room_id = ?";
        PreparedStatement preparedStatement=connectdatabase.prepareStatement(Sqldata);

        preparedStatement.setObject(1,type);
        preparedStatement.setObject(2,pernight);
        preparedStatement.setObject(3,maxguest);
        preparedStatement.setObject(4,availibility);
        preparedStatement.setObject(5,description);
        preparedStatement.setObject(6,floor);
        preparedStatement.setObject(7,roomid);

        preparedStatement.executeUpdate();
    }
    @Override
    public void DeleteButtonAction(String value) throws SQLException {
        Connection connect =DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_reservation_system","root","12345");
        String SQL="DELETE FROM rooms WHERE room_id =?";
        PreparedStatement prepstatement = connect.prepareStatement(SQL);

        prepstatement.setObject(1,value);
        prepstatement.execute();
    }

    @Override
    public  ObservableList<RoomInfoDTO> getAllRoomDetails() throws SQLException {

        ObservableList<RoomInfoDTO>roomDetails= FXCollections.observableArrayList();

        Connection connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_reservation_system","root","12345");
        PreparedStatement preparedStatement=connection.prepareStatement("SELECT * FROM rooms");
        ResultSet resultSet=preparedStatement.executeQuery();

        while (resultSet.next()){
            RoomInfoDTO roomInfoDTO=new RoomInfoDTO(

                    resultSet.getString("room_id"),
                    resultSet.getString("type"),
                    resultSet.getDouble("price_per_night"),
                    resultSet.getInt("max_guests"),
                    resultSet.getBoolean("availability"),
                    resultSet.getString("description"),
                    resultSet.getInt("floor")

            );
            //System.out.println(roomInfoDTO);
            roomDetails.add(roomInfoDTO);
        }
        return roomDetails;
    }

}
