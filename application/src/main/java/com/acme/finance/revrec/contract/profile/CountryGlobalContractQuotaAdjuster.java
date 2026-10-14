package com.acme.finance.revrec.contract.profile;

import java.util.Map;

public record CountryGlobalContractQuotaAdjuster(Map<String, Double> factors) implements GlobalContractQuotaStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(GlobalContractQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
