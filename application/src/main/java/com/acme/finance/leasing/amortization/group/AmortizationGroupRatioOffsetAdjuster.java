package com.acme.finance.leasing.amortization.group;

public record AmortizationGroupRatioOffsetAdjuster(double weight) implements AmortizationGroupStep {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(AmortizationGroup item, double value) {
        return value + item.getRatio() * weight;
    }
}
