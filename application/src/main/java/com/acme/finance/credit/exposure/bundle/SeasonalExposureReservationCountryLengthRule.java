package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalExposureReservationCountryLengthRule(int maxLength) implements SeasonalExposureReservationRule {
    @Override
    public List<String> check(SeasonalExposureReservation item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
