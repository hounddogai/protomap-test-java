package com.acme.finance.spendctl.policybreach.draft;

public record PercentPolicyBreachDraftAdjuster(double percent) implements PolicyBreachDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
