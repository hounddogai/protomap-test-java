package com.acme.finance.fpna.scenario.recorditem;

public record MinimumScenarioPlanAdjuster(double minimum) implements ScenarioPlanAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
