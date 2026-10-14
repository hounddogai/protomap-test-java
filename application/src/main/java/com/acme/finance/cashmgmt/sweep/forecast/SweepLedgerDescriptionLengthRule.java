package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.ArrayList;
import java.util.List;

public record SweepLedgerDescriptionLengthRule(int maxLength) implements SweepLedgerRule {
    @Override
    public List<String> check(SweepLedger item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
