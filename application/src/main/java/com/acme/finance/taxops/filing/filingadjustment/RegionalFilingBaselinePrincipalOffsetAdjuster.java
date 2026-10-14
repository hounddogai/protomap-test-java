package com.acme.finance.taxops.filing.filingadjustment;

public record RegionalFilingBaselinePrincipalOffsetAdjuster(double weight) implements RegionalFilingBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(RegionalFilingBaseline item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
