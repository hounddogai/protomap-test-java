package com.acme.finance.cashmgmt.cashposition.agreement;

public record ScheduledCashPositionAgreementValueDateOffsetAdjuster(
        double weight) implements ScheduledCashPositionAgreementFactor {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(ScheduledCashPositionAgreement item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
