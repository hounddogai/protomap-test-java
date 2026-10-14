package com.acme.finance.revrec.deferral.proposal;

public record DeferralLedgerEndsAtOffsetAdjuster(double weight) implements DeferralLedgerStep {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(DeferralLedger item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
