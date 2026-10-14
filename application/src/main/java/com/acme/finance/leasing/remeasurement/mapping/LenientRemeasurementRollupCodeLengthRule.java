package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementRollupCodeLengthRule(int maxLength) implements LenientRemeasurementRollupRule {
    @Override
    public List<String> check(LenientRemeasurementRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
