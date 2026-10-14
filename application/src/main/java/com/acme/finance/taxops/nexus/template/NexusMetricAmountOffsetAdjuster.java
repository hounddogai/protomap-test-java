package com.acme.finance.taxops.nexus.template;

public record NexusMetricAmountOffsetAdjuster(double weight) implements NexusMetricStep {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(NexusMetric item, double value) {
        return value + item.getAmount() * weight;
    }
}
