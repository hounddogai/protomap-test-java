package com.acme.finance.spendctl.vendorspend.review;

import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendLedgerInterestRateRangeRule(
        double min,
        double max) implements RegionalVendorSpendLedgerRule {
    @Override
    public List<String> check(RegionalVendorSpendLedger item) {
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
