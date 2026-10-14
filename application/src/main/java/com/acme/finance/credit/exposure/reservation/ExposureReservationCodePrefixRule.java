package com.acme.finance.credit.exposure.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ExposureReservationCodePrefixRule(String prefix) implements ExposureReservationRule {
    @Override
    public List<String> check(ExposureReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
