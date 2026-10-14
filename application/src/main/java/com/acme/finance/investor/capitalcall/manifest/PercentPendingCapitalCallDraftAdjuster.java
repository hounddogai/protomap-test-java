package com.acme.finance.investor.capitalcall.manifest;

public record PercentPendingCapitalCallDraftAdjuster(double percent) implements PendingCapitalCallDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingCapitalCallDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
