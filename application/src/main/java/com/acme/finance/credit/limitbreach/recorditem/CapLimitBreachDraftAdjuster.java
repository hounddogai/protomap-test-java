package com.acme.finance.credit.limitbreach.recorditem;

public record CapLimitBreachDraftAdjuster(double cap) implements LimitBreachDraftFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachDraft item, double value) {
        return Math.min(value, cap);
    }
}
