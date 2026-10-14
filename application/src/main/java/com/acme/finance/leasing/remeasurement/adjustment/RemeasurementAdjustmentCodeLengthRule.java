package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementAdjustmentCodeLengthRule(int maxLength) implements RemeasurementAdjustmentRule {
    @Override
    public List<String> check(RemeasurementAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
