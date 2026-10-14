package com.acme.finance.regreport.statutoryreturn.draft;

public record MinimumStatutoryReturnScoreAdjuster(double minimum) implements StatutoryReturnScoreModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
