package com.acme.finance.credit.covenant.mapping;

public record CovenantCheckpointFloorValueOffsetAdjuster(double weight) implements CovenantCheckpointModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(CovenantCheckpoint item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
