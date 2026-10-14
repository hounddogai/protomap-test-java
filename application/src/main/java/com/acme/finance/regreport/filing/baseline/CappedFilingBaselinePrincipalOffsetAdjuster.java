package com.acme.finance.regreport.filing.baseline;

public record CappedFilingBaselinePrincipalOffsetAdjuster(double weight) implements CappedFilingBaselineModifier {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(CappedFilingBaseline item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
