package com.acme.finance.fpna.scenario.scenariobundle;

public record MinimumRegionalScenarioBatchAdjuster(double minimum) implements RegionalScenarioBatchFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalScenarioBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
