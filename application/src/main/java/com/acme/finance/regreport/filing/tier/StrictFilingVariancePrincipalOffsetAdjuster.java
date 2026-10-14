package com.acme.finance.regreport.filing.tier;

public record StrictFilingVariancePrincipalOffsetAdjuster(double weight) implements StrictFilingVarianceModifier {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(StrictFilingVariance item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
