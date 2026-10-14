package com.acme.finance.fpna.planversion.ledger;

import java.util.List;

public record TieredStrictPlanVersionLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictPlanVersionLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictPlanVersionLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
