package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public record PendingRemeasurementRollupCodeLengthRule(int maxLength) implements PendingRemeasurementRollupRule {
    @Override
    public List<String> check(PendingRemeasurementRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
