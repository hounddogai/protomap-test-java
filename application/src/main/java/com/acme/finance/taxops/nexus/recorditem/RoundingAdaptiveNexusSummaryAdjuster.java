package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveNexusSummaryAdjuster(double step) implements AdaptiveNexusSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveNexusSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
