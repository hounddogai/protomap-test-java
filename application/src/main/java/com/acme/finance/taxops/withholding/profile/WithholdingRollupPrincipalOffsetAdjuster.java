package com.acme.finance.taxops.withholding.profile;

public record WithholdingRollupPrincipalOffsetAdjuster(double weight) implements WithholdingRollupFactor {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(WithholdingRollup item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
