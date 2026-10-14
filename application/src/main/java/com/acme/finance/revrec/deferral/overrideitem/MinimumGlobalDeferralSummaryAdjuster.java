package com.acme.finance.revrec.deferral.overrideitem;

public record MinimumGlobalDeferralSummaryAdjuster(double minimum) implements GlobalDeferralSummaryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalDeferralSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
