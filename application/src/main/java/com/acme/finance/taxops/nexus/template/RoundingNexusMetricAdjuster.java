package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusMetricAdjuster(double step) implements NexusMetricStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
