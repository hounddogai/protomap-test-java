package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseDigestAdjuster(double step) implements RightOfUseDigestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
