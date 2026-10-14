package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionAgreementAdjuster(double step) implements PlanVersionAgreementModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
