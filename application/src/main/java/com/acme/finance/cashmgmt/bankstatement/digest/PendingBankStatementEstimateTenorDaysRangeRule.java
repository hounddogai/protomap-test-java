package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.List;

public record PendingBankStatementEstimateTenorDaysRangeRule(
        int min,
        int max) implements PendingBankStatementEstimateRule {
    @Override
    public List<String> check(PendingBankStatementEstimate item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
