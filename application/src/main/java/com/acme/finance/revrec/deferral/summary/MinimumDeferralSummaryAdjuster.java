package com.acme.finance.revrec.deferral.summary;

public record MinimumDeferralSummaryAdjuster(double minimum) implements DeferralSummaryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DeferralSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
