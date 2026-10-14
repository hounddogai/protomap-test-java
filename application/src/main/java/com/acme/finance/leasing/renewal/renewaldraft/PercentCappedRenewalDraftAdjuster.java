package com.acme.finance.leasing.renewal.renewaldraft;

public record PercentCappedRenewalDraftAdjuster(double percent) implements CappedRenewalDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedRenewalDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
