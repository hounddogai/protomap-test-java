package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;

public record BankStatementEstimateMinimumRangeRule(double min, double max) implements BankStatementEstimateRule {
    @Override
    public List<String> check(BankStatementEstimate item) {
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
