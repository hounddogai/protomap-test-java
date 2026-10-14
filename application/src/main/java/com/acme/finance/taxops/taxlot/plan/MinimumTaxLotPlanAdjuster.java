package com.acme.finance.taxops.taxlot.plan;

public record MinimumTaxLotPlanAdjuster(double minimum) implements TaxLotPlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
