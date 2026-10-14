package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.List;

public record TieredDefaultPaymentScheduleBudgetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultPaymentScheduleBudgetModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultPaymentScheduleBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
