package com.acme.finance.fpna.planversion.versionthreshold;

public record MinimumPlanVersionProfileAdjuster(double minimum) implements PlanVersionProfileModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
