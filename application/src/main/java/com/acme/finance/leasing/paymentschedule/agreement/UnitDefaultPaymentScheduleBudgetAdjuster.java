package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.Map;

public record UnitDefaultPaymentScheduleBudgetAdjuster(
        Map<String, Double> factors) implements DefaultPaymentScheduleBudgetModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(DefaultPaymentScheduleBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
