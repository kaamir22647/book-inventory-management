package com.example.assesment.DTOs;

import java.util.ArrayList;
import java.util.List;

public class BookResponseDTO {
    private Long id;
    private String name;
    private List<LocationAvailabilityDTO> locations = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<LocationAvailabilityDTO> getLocations() {
        return locations;
    }

    public void setLocations(List<LocationAvailabilityDTO> locations) {
        this.locations = locations;
    }
}
