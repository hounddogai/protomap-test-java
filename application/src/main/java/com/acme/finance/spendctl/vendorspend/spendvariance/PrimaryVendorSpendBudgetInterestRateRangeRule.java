package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVendorSpendBudgetInterestRateRangeRule(
        double min,
        double max) implements PrimaryVendorSpendBudgetRule {
    @Override
    public List<String> check(PrimaryVendorSpendBudget item) {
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
