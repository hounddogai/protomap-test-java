package com.acme.finance.closeops.consolidation.agreement;

public record PercentPendingConsolidationAgreementAdjuster(
        double percent) implements PendingConsolidationAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingConsolidationAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
