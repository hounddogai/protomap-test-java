package com.acme.finance.fpna.scenario.recorditem;

public record MinimumScenarioReservationAdjuster(double minimum) implements ScenarioReservationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
