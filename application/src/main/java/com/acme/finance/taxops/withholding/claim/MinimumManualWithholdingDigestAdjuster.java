package com.acme.finance.taxops.withholding.claim;

public record MinimumManualWithholdingDigestAdjuster(double minimum) implements ManualWithholdingDigestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualWithholdingDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
