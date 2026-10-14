package com.acme.finance.taxops.filing.recorditem;

public record PercentTieredFilingAgreementAdjuster(double percent) implements TieredFilingAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredFilingAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
