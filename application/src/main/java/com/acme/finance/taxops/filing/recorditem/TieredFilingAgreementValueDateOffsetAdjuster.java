package com.acme.finance.taxops.filing.recorditem;

public record TieredFilingAgreementValueDateOffsetAdjuster(double weight) implements TieredFilingAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(TieredFilingAgreement item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
