package com.acme.finance.closeops.consolidation.agreement;

import java.util.List;

public record TieredPendingConsolidationAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingConsolidationAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingConsolidationAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
