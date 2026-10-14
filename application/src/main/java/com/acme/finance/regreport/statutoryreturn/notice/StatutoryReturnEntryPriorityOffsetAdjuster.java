package com.acme.finance.regreport.statutoryreturn.notice;

public record StatutoryReturnEntryPriorityOffsetAdjuster(double weight) implements StatutoryReturnEntryAdjuster {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnEntry item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
