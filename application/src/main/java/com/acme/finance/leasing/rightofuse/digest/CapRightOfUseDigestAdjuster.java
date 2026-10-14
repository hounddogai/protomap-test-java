package com.acme.finance.leasing.rightofuse.digest;

public record CapRightOfUseDigestAdjuster(double cap) implements RightOfUseDigestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RightOfUseDigest item, double value) {
        return Math.min(value, cap);
    }
}
