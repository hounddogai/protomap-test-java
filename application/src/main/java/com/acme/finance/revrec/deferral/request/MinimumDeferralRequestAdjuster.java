package com.acme.finance.revrec.deferral.request;

public record MinimumDeferralRequestAdjuster(double minimum) implements DeferralRequestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DeferralRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
