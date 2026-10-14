package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public record GlobalRenewalPolicyInterestRateRangeRule(double min, double max) implements GlobalRenewalPolicyRule {
    @Override
    public List<String> check(GlobalRenewalPolicy item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
