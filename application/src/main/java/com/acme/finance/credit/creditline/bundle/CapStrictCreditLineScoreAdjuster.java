package com.acme.finance.credit.creditline.bundle;

public record CapStrictCreditLineScoreAdjuster(double cap) implements StrictCreditLineScoreFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictCreditLineScore item, double value) {
        return Math.min(value, cap);
    }
}
