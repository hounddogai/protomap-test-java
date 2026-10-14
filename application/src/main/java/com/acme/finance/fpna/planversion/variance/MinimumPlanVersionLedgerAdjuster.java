package com.acme.finance.fpna.planversion.variance;

public record MinimumPlanVersionLedgerAdjuster(double minimum) implements PlanVersionLedgerFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
