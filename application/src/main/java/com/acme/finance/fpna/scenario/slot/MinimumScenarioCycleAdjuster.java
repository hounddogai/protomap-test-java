package com.acme.finance.fpna.scenario.slot;

public record MinimumScenarioCycleAdjuster(double minimum) implements ScenarioCycleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
