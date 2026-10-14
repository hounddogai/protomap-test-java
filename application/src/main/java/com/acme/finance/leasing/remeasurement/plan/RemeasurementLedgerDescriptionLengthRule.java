package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementLedgerDescriptionLengthRule(int maxLength) implements RemeasurementLedgerRule {
    @Override
    public List<String> check(RemeasurementLedger item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
