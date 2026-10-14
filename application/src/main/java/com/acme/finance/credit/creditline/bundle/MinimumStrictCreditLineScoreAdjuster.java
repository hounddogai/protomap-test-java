package com.acme.finance.credit.creditline.bundle;

public record MinimumStrictCreditLineScoreAdjuster(double minimum) implements StrictCreditLineScoreFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictCreditLineScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
