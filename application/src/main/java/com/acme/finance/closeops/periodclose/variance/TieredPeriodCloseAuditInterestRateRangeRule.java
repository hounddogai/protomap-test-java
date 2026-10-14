package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record TieredPeriodCloseAuditInterestRateRangeRule(
        double min,
        double max) implements TieredPeriodCloseAuditRule {
    @Override
    public List<String> check(TieredPeriodCloseAudit item) {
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
