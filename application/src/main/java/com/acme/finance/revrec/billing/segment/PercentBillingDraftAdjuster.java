package com.acme.finance.revrec.billing.segment;

public record PercentBillingDraftAdjuster(double percent) implements BillingDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
