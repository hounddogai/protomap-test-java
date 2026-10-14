package com.acme.finance.investor.capitalcall.rule;

public record PercentCapitalCallDraftAdjuster(double percent) implements CapitalCallDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
