package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public record AccrualAgreementCostRangeRule(double min, double max) implements AccrualAgreementRule {
    @Override
    public List<String> check(AccrualAgreement item) {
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
