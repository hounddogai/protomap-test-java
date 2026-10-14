package com.acme.finance.fpna.scenario.mapping;

public record ScenarioBatchCapacityOffsetAdjuster(double weight) implements ScenarioBatchModifier {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(ScenarioBatch item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
