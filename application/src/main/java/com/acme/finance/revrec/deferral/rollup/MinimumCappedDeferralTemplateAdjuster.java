package com.acme.finance.revrec.deferral.rollup;

public record MinimumCappedDeferralTemplateAdjuster(double minimum) implements CappedDeferralTemplateStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedDeferralTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
