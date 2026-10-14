package com.acme.finance.leasing.rightofuse.proposal;

public record MinimumRightOfUseMappingAdjuster(double minimum) implements RightOfUseMappingFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
