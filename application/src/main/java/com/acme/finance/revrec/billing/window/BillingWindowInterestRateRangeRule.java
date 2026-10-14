package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;

public record BillingWindowInterestRateRangeRule(double min, double max) implements BillingWindowRule {
    @Override
    public List<String> check(BillingWindow item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
