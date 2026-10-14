package com.acme.finance.regreport.statutoryreturn.variance;

public record MinimumManualStatutoryReturnScoreAdjuster(double minimum) implements ManualStatutoryReturnScoreModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualStatutoryReturnScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
