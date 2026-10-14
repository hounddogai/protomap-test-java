package com.acme.finance.fpna.planversion.versionrollup;

public record MinimumPlanVersionAuditAdjuster(double minimum) implements PlanVersionAuditFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
