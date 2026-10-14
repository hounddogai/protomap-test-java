package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public record RollingSweepForecastLedgerCodeLengthRule(int maxLength) implements RollingSweepForecastRule {
    @Override
    public List<String> check(RollingSweepForecast item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
