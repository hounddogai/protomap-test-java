package com.acme.finance.fpna.scenario.allocation;

public record ScenarioAllocationBookingDateOffsetAdjuster(double weight) implements ScenarioAllocationModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(ScenarioAllocation item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
