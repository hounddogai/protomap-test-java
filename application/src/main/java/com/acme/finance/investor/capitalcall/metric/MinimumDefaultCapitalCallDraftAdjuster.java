package com.acme.finance.investor.capitalcall.metric;

public record MinimumDefaultCapitalCallDraftAdjuster(double minimum) implements DefaultCapitalCallDraftModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultCapitalCallDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
