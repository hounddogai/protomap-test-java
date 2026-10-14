package com.acme.finance.investor.capitalcall.manifest;

public record PendingCapitalCallDraftCapacityOffsetAdjuster(double weight) implements PendingCapitalCallDraftAdjuster {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(PendingCapitalCallDraft item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
