package com.acme.finance.spendctl.policybreach.baseline;

public record CapPolicyBreachManifestAdjuster(double cap) implements PolicyBreachManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachManifest item, double value) {
        return Math.min(value, cap);
    }
}
