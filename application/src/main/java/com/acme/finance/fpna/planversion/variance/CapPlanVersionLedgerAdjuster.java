package com.acme.finance.fpna.planversion.variance;

public record CapPlanVersionLedgerAdjuster(double cap) implements PlanVersionLedgerFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionLedger item, double value) {
        return Math.min(value, cap);
    }
}
