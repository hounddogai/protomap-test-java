package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallLedgerCostRangeRule(double min, double max) implements CapitalCallLedgerRule {
    @Override
    public List<String> check(CapitalCallLedger item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
