package com.acme.finance.fpna.planversion.versionrollup;

public record CapPlanVersionAuditAdjuster(double cap) implements PlanVersionAuditFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionAudit item, double value) {
        return Math.min(value, cap);
    }
}
