package com.acme.finance.closeops.periodclose.mapping;

public record PercentPeriodCloseMappingAdjuster(double percent) implements PeriodCloseMappingModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
