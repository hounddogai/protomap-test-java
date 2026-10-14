package com.acme.finance.regreport.filing.tier;

public record TieredFilingTierPrincipalOffsetAdjuster(double weight) implements TieredFilingTierAdjuster {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(TieredFilingTier item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
