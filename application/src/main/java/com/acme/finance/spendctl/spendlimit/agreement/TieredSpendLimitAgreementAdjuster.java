package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.List;

public record TieredSpendLimitAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SpendLimitAgreementStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SpendLimitAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
