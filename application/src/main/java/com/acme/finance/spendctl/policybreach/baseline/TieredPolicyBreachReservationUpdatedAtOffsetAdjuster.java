package com.acme.finance.spendctl.policybreach.baseline;

public record TieredPolicyBreachReservationUpdatedAtOffsetAdjuster(
        double weight) implements TieredPolicyBreachReservationStep {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(TieredPolicyBreachReservation item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
