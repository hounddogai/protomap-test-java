package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementCycleSourceLengthRule(int maxLength) implements RemeasurementCycleRule {
    @Override
    public List<String> check(RemeasurementCycle item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
