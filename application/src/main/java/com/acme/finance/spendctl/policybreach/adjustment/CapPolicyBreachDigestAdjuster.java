package com.acme.finance.spendctl.policybreach.adjustment;

public record CapPolicyBreachDigestAdjuster(double cap) implements PolicyBreachDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachDigest item, double value) {
        return Math.min(value, cap);
    }
}
