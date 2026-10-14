package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementWindowCodeLengthRule(int maxLength) implements LenientRemeasurementWindowRule {
    @Override
    public List<String> check(LenientRemeasurementWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
