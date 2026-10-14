package com.acme.finance.credit.creditline.score;

public record MinimumCreditLineTierAdjuster(double minimum) implements CreditLineTierAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
