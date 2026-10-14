package com.acme.finance.taxops.withholding.withholdingreview;

public record CapWithholdingCycleAdjuster(double cap) implements WithholdingCycleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingCycle item, double value) {
        return Math.min(value, cap);
    }
}
