package com.acme.finance.credit.creditline.plan;

public record MinimumCreditLineProfileAdjuster(double minimum) implements CreditLineProfileFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
