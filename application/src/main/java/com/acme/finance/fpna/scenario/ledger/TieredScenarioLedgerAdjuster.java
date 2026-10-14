package com.acme.finance.fpna.scenario.ledger;

import java.util.List;

public record TieredScenarioLedgerAdjuster(List<Double> bounds, List<Double> rates) implements ScenarioLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScenarioLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
