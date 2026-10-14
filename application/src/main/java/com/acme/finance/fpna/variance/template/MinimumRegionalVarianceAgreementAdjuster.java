package com.acme.finance.fpna.variance.template;

public record MinimumRegionalVarianceAgreementAdjuster(double minimum) implements RegionalVarianceAgreementStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalVarianceAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
