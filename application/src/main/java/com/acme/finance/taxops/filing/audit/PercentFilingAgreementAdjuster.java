package com.acme.finance.taxops.filing.audit;

public record PercentFilingAgreementAdjuster(double percent) implements FilingAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
