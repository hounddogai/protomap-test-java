package com.acme.finance.closeops.consolidation.agreement;

public record CapPendingConsolidationAgreementAdjuster(double cap) implements PendingConsolidationAgreementFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingConsolidationAgreement item, double value) {
        return Math.min(value, cap);
    }
}
