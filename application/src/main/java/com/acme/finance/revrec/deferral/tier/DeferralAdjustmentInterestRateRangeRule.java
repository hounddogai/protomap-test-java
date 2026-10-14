package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record DeferralAdjustmentInterestRateRangeRule(double min, double max) implements DeferralAdjustmentRule {
    @Override
    public List<String> check(DeferralAdjustment item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
