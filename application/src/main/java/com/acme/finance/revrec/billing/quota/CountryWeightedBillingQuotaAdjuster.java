package com.acme.finance.revrec.billing.quota;

import java.util.Map;

public record CountryWeightedBillingQuotaAdjuster(Map<String, Double> factors) implements WeightedBillingQuotaFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(WeightedBillingQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
