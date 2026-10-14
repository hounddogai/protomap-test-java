package com.acme.finance.leasing.amortization.audit;

import java.util.Map;

public record CountryAmortizationAuditAdjuster(Map<String, Double> factors) implements AmortizationAuditModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(AmortizationAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
