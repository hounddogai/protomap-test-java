package com.acme.finance.spendctl.policybreach.baseline;

public record MinimumPolicyBreachManifestAdjuster(double minimum) implements PolicyBreachManifestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
