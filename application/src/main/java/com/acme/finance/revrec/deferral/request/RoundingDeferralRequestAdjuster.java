package com.acme.finance.revrec.deferral.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralRequestAdjuster(double step) implements DeferralRequestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
