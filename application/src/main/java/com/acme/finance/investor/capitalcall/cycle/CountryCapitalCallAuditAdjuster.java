package com.acme.finance.investor.capitalcall.cycle;

import java.util.Map;

public record CountryCapitalCallAuditAdjuster(Map<String, Double> factors) implements CapitalCallAuditAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(CapitalCallAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
