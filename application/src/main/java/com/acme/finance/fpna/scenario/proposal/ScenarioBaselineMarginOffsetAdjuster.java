package com.acme.finance.fpna.scenario.proposal;

public record ScenarioBaselineMarginOffsetAdjuster(double weight) implements ScenarioBaselineModifier {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(ScenarioBaseline item, double value) {
        return value + item.getMargin() * weight;
    }
}
