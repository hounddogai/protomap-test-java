package com.acme.finance.fpna.headcountplan.manifest;

public record MinimumHeadcountPlanManifestAdjuster(double minimum) implements HeadcountPlanManifestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
