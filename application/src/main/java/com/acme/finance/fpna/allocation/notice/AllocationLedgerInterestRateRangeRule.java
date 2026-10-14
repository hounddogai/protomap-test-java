package com.acme.finance.fpna.allocation.notice;

import java.util.ArrayList;
import java.util.List;

public record AllocationLedgerInterestRateRangeRule(double min, double max) implements AllocationLedgerRule {
    @Override
    public List<String> check(AllocationLedger item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
