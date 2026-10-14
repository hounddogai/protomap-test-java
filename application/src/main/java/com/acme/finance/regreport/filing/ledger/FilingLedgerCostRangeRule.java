package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public record FilingLedgerCostRangeRule(double min, double max) implements FilingLedgerRule {
    @Override
    public List<String> check(FilingLedger item) {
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
