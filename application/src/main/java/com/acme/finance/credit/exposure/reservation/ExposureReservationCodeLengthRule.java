package com.acme.finance.credit.exposure.reservation;

import java.util.ArrayList;
import java.util.List;

public record ExposureReservationCodeLengthRule(int maxLength) implements ExposureReservationRule {
    @Override
    public List<String> check(ExposureReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
