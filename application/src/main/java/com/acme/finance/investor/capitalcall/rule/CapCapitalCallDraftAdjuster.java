package com.acme.finance.investor.capitalcall.rule;

public record CapCapitalCallDraftAdjuster(double cap) implements CapitalCallDraftFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallDraft item, double value) {
        return Math.min(value, cap);
    }
}
