package com.acme.finance.regreport.statutoryreturn.cycle;

public record WeightedStatutoryReturnCycleVersionOffsetAdjuster(
        double weight) implements WeightedStatutoryReturnCycleModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(WeightedStatutoryReturnCycle item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
