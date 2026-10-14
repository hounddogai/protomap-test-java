package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanAgreementAdjuster(double step) implements HeadcountPlanAgreementStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
