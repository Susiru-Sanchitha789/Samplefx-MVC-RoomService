package model.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class RoomInfoDTO {
    private String RoomId;

    private String Type;

    private Double PriseperNight;

    private Integer MaxGuests;

    private Boolean Availibility;

    private String Description;

    private Integer Floor;

}
