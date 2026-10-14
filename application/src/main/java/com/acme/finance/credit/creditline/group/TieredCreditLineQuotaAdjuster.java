package com.acme.finance.credit.creditline.group;

import java.util.List;

public record TieredCreditLineQuotaAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CreditLineQuotaModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CreditLineQuota item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
