package com.acme.finance.closeops.periodclose.rollup;

public record CapPeriodCloseTemplateAdjuster(double cap) implements PeriodCloseTemplateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseTemplate item, double value) {
        return Math.min(value, cap);
    }
}
