package com.acme.finance.taxops.withholding.withholdingreview;

public record PercentWithholdingCycleAdjuster(double percent) implements WithholdingCycleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
