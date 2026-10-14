package com.acme.finance.fpna.planversion.ledger;

public record PercentPlanVersionPolicyAdjuster(double percent) implements PlanVersionPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PlanVersionPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
