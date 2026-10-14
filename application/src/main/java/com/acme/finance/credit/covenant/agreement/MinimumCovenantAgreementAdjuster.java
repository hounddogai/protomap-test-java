package com.acme.finance.credit.covenant.agreement;

public record MinimumCovenantAgreementAdjuster(double minimum) implements CovenantAgreementStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
