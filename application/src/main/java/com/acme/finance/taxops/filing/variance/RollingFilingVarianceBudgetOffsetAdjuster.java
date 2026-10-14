package com.acme.finance.taxops.filing.variance;

public record RollingFilingVarianceBudgetOffsetAdjuster(double weight) implements RollingFilingVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(RollingFilingVariance item, double value) {
        return value + item.getBudget() * weight;
    }
}
