package com.acme.finance.taxops.withholding.withholdingbundle;

public record CapCappedWithholdingBundleAdjuster(double cap) implements CappedWithholdingBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedWithholdingBundle item, double value) {
        return Math.min(value, cap);
    }
}
