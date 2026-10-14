package com.acme.finance.leasing.rightofuse.metric;

public record MinimumRightOfUseAgreementAdjuster(double minimum) implements RightOfUseAgreementModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
