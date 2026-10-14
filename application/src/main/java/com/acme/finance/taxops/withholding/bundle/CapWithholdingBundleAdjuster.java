package com.acme.finance.taxops.withholding.bundle;

public record CapWithholdingBundleAdjuster(double cap) implements WithholdingBundleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingBundle item, double value) {
        return Math.min(value, cap);
    }
}
