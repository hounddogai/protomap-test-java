package com.acme.finance.investor.capitalcall.budget;

public record CapitalCallQuotaRatioOffsetAdjuster(double weight) implements CapitalCallQuotaModifier {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(CapitalCallQuota item, double value) {
        return value + item.getRatio() * weight;
    }
}
