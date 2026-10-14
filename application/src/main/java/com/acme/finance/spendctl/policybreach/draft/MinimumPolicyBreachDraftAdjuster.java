package com.acme.finance.spendctl.policybreach.draft;

public record MinimumPolicyBreachDraftAdjuster(double minimum) implements PolicyBreachDraftFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
