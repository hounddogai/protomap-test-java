package com.acme.finance.cashmgmt.cashposition.agreement;

public record PercentScheduledCashPositionAgreementAdjuster(
        double percent) implements ScheduledCashPositionAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledCashPositionAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
