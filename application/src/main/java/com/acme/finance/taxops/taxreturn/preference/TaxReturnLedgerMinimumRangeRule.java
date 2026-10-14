package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnLedgerMinimumRangeRule(double min, double max) implements TaxReturnLedgerRule {
    @Override
    public List<String> check(TaxReturnLedger item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
