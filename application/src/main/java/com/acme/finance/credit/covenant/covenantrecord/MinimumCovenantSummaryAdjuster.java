package com.acme.finance.credit.covenant.covenantrecord;

public record MinimumCovenantSummaryAdjuster(double minimum) implements CovenantSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
