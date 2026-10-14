package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.ArrayList;
import java.util.List;

public record SweepLedgerLabelLengthRule(int maxLength) implements SweepLedgerRule {
    @Override
    public List<String> check(SweepLedger item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
