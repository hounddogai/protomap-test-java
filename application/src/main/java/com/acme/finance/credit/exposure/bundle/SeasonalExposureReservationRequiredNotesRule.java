package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalExposureReservationRequiredNotesRule(String message) implements SeasonalExposureReservationRule {
    @Override
    public List<String> check(SeasonalExposureReservation item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
