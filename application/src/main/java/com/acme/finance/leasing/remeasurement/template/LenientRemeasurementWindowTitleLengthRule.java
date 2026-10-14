package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementWindowTitleLengthRule(int maxLength) implements LenientRemeasurementWindowRule {
    @Override
    public List<String> check(LenientRemeasurementWindow item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
