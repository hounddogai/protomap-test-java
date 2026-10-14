package com.acme.finance.credit.limitbreach.recorditem;

public record PercentLimitBreachDraftAdjuster(double percent) implements LimitBreachDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LimitBreachDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
