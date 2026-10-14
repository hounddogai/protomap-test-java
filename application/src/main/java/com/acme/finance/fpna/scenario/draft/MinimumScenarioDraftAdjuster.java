package com.acme.finance.fpna.scenario.draft;

public record MinimumScenarioDraftAdjuster(double minimum) implements ScenarioDraftAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
