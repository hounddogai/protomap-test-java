package com.acme.finance.fpna.scenario.template;

public record ScenarioRequestBookingDateOffsetAdjuster(double weight) implements ScenarioRequestAdjuster {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(ScenarioRequest item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
