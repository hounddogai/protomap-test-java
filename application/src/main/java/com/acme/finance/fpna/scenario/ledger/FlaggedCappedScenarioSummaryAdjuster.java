package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedScenarioSummaryAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedScenarioSummaryModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedScenarioSummary item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
