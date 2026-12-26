package com.workintech.s18d4.dto;

public record AddressResponse(
        long id,
        String street,
        String no,
        String city,
        String country,
        String description
) {
}