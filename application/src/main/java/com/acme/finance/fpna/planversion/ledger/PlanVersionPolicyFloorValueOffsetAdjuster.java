package com.acme.finance.fpna.planversion.ledger;

public record PlanVersionPolicyFloorValueOffsetAdjuster(double weight) implements PlanVersionPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(PlanVersionPolicy item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
