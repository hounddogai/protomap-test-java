package com.acme.finance.closeops.periodclose.agreement;

public record MinimumPeriodCloseAgreementAdjuster(double minimum) implements PeriodCloseAgreementStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
