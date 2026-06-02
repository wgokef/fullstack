package ru.parus.chirp.model.dto.gift;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GiftDto {
    private Long id;
    private Long fromUserId;
    private String fromUsername;
    private Long toUserId;
    private String toUsername;
    private GiftTypeDto giftType;
    private String comment;
    private LocalDateTime createdAt;
}