package com.acme.finance.revrec.billing.quota;

import java.util.List;

public record TieredBillingQuotaAdjuster(List<Double> bounds, List<Double> rates) implements BillingQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BillingQuota item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
