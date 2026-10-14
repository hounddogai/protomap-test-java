package com.acme.finance.revrec.deferral.overrideitem;

public record CappedDeferralRecordInterestRateOffsetAdjuster(double weight) implements CappedDeferralRecordModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(CappedDeferralRecord item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
