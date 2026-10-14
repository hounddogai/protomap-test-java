package com.acme.finance.spendctl.policybreach.draft;

public record PolicyBreachDraftRevisionOffsetAdjuster(double weight) implements PolicyBreachDraftFactor {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachDraft item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
