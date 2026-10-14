package com.acme.finance.spendctl.policybreach.draft;

public record CapPolicyBreachDraftAdjuster(double cap) implements PolicyBreachDraftFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachDraft item, double value) {
        return Math.min(value, cap);
    }
}
