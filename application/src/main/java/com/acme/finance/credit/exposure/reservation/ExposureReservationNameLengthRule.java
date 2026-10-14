package com.acme.finance.credit.exposure.reservation;

import java.util.ArrayList;
import java.util.List;

public record ExposureReservationNameLengthRule(int maxLength) implements ExposureReservationRule {
    @Override
    public List<String> check(ExposureReservation item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
