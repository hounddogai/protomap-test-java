package com.acme.finance.credit.creditline.score;

public record MinimumCreditLineScoreAdjuster(double minimum) implements CreditLineScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
