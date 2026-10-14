package com.acme.finance.credit.creditline.lineplan;

import java.util.List;

public record TieredCreditLineAuditAdjuster(List<Double> bounds, List<Double> rates) implements CreditLineAuditStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CreditLineAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
