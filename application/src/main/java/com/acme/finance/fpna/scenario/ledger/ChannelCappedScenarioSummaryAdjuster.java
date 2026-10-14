package com.acme.finance.fpna.scenario.ledger;

import java.util.Map;

public record ChannelCappedScenarioSummaryAdjuster(
        Map<String, Double> factors) implements CappedScenarioSummaryModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(CappedScenarioSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
