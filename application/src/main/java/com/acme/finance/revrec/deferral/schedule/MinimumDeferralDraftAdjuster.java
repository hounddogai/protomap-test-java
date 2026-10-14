package com.acme.finance.revrec.deferral.schedule;

public record MinimumDeferralDraftAdjuster(double minimum) implements DeferralDraftAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DeferralDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
