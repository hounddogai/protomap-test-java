package com.acme.finance.spendctl.policybreach.baseline;

public record PercentPolicyBreachManifestAdjuster(double percent) implements PolicyBreachManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
