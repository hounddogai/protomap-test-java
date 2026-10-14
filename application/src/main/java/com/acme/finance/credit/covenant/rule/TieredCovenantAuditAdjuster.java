package com.acme.finance.credit.covenant.rule;

import java.util.List;

public record TieredCovenantAuditAdjuster(List<Double> bounds, List<Double> rates) implements CovenantAuditModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CovenantAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
