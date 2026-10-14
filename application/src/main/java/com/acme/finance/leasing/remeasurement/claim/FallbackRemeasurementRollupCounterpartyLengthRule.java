package com.acme.finance.leasing.remeasurement.claim;

import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementRollupCounterpartyLengthRule(
        int maxLength) implements FallbackRemeasurementRollupRule {
    @Override
    public List<String> check(FallbackRemeasurementRollup item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
