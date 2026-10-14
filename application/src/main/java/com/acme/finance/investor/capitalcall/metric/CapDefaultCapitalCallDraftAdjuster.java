package com.acme.finance.investor.capitalcall.metric;

public record CapDefaultCapitalCallDraftAdjuster(double cap) implements DefaultCapitalCallDraftModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultCapitalCallDraft item, double value) {
        return Math.min(value, cap);
    }
}
