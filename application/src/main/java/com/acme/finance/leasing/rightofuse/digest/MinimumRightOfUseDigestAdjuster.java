package com.acme.finance.leasing.rightofuse.digest;

public record MinimumRightOfUseDigestAdjuster(double minimum) implements RightOfUseDigestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
