package com.acme.finance.revrec.contract.quota;

import java.util.Map;

public record LabelTieredContractQuotaAdjuster(Map<String, Double> factors) implements TieredContractQuotaModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TieredContractQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
