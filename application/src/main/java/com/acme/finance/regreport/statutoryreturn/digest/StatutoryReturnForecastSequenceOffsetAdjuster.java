package com.acme.finance.regreport.statutoryreturn.digest;

public record StatutoryReturnForecastSequenceOffsetAdjuster(double weight) implements StatutoryReturnForecastFactor {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnForecast item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
