package com.acme.finance.revrec.standaloneprice.window;

public record MinimumStandalonePriceAssignmentAdjuster(double minimum) implements StandalonePriceAssignmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
