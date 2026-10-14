package com.acme.finance.taxops.taxreturn.score;

import java.util.List;

public record TieredTaxReturnAuditAdjuster(List<Double> bounds, List<Double> rates) implements TaxReturnAuditStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxReturnAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
