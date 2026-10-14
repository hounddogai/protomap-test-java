package com.acme.finance.fpna.planversion.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionPolicyAdjuster(double step) implements PlanVersionPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
