package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalExposureReservationCodeLengthRule(int maxLength) implements SeasonalExposureReservationRule {
    @Override
    public List<String> check(SeasonalExposureReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
