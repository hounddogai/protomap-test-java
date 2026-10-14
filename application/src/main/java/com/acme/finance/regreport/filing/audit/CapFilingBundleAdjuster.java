package com.acme.finance.regreport.filing.audit;

public record CapFilingBundleAdjuster(double cap) implements FilingBundleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingBundle item, double value) {
        return Math.min(value, cap);
    }
}
