package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.Map;

public record CountryFallbackReceiptQuotaAdjuster(Map<String, Double> factors) implements FallbackReceiptQuotaAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(FallbackReceiptQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
