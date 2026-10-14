package com.acme.finance.closeops.consolidation.request;

public record PercentPrimaryConsolidationAgreementAdjuster(
        double percent) implements PrimaryConsolidationAgreementStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryConsolidationAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
