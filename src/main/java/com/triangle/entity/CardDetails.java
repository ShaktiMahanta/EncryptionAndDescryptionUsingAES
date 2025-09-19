package com.triangle.entity;

import com.triangle.config.AesEncryptor;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class CardDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Convert(converter = AesEncryptor.class)
    private String cardHolderName;

    @Convert(converter = AesEncryptor.class)
    private int cvv;

    @Convert(converter = AesEncryptor.class)
    private Double amount;

    @Convert(converter = AesEncryptor.class)
    private Boolean isActive;
}
