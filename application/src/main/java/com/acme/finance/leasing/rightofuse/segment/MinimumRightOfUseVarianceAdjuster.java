package com.acme.finance.leasing.rightofuse.segment;

public record MinimumRightOfUseVarianceAdjuster(double minimum) implements RightOfUseVarianceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
