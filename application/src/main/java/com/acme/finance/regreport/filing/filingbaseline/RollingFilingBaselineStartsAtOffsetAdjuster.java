package com.acme.finance.regreport.filing.filingbaseline;

public record RollingFilingBaselineStartsAtOffsetAdjuster(double weight) implements RollingFilingBaselineFactor {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(RollingFilingBaseline item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
