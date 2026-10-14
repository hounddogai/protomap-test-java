package com.acme.finance.taxops.taxreturn.returngroup;

public record CapRegionalTaxReturnProfileAdjuster(double cap) implements RegionalTaxReturnProfileFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalTaxReturnProfile item, double value) {
        return Math.min(value, cap);
    }
}
