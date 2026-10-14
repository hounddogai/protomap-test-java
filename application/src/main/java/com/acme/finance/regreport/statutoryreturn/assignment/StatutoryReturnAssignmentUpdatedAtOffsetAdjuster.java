package com.acme.finance.regreport.statutoryreturn.assignment;

public record StatutoryReturnAssignmentUpdatedAtOffsetAdjuster(double weight) implements StatutoryReturnAssignmentStep {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnAssignment item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
