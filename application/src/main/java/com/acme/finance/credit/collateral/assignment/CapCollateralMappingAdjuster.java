package com.acme.finance.credit.collateral.assignment;

public record CapCollateralMappingAdjuster(double cap) implements CollateralMappingModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralMapping item, double value) {
        return Math.min(value, cap);
    }
}
