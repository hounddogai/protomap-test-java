package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public record RegionalCapitalCallLedgerAmountRangeRule(
        double min,
        double max) implements RegionalCapitalCallLedgerRule {
    @Override
    public List<String> check(RegionalCapitalCallLedger item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
