package com.acme.finance.regreport.statutoryreturn.returndraft;

public record AdaptiveStatutoryReturnDraftRetriesOffsetAdjuster(
        double weight) implements AdaptiveStatutoryReturnDraftStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(AdaptiveStatutoryReturnDraft item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
