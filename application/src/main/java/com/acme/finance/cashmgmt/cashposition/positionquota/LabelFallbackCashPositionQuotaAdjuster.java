package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.Map;

public record LabelFallbackCashPositionQuotaAdjuster(
        Map<String, Double> factors) implements FallbackCashPositionQuotaStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FallbackCashPositionQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
