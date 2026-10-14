package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementOverrideTitleLengthRule(int maxLength) implements RemeasurementOverrideRule {
    @Override
    public List<String> check(RemeasurementOverride item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
