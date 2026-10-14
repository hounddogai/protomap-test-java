package com.acme.finance.taxops.taxlot.cycle;

public record CapPendingTaxLotDraftAdjuster(double cap) implements PendingTaxLotDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingTaxLotDraft item, double value) {
        return Math.min(value, cap);
    }
}
