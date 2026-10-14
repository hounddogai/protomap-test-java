package com.acme.finance.credit.creditline.group;

public record MinimumCreditLineVarianceAdjuster(double minimum) implements CreditLineVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
