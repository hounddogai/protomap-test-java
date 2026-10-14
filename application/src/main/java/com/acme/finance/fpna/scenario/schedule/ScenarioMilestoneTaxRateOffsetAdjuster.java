package com.acme.finance.fpna.scenario.schedule;

public record ScenarioMilestoneTaxRateOffsetAdjuster(double weight) implements ScenarioMilestoneStep {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(ScenarioMilestone item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
