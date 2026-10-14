package com.acme.finance.revrec.deferral.overrideitem;

public record PercentCappedDeferralRecordAdjuster(double percent) implements CappedDeferralRecordModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedDeferralRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
