package com.acme.finance.closeops.consolidation.agreement;

public record PendingConsolidationAgreementBookingDateOffsetAdjuster(
        double weight) implements PendingConsolidationAgreementFactor {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(PendingConsolidationAgreement item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
