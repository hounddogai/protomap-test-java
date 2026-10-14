package com.acme.finance.leasing.amortization.reservation;

import java.util.Map;

public record TitleTieredAmortizationAuditAdjuster(Map<String, Double> factors) implements TieredAmortizationAuditStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TieredAmortizationAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
