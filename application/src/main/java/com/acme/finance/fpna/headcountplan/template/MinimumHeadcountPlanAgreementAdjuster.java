package com.acme.finance.fpna.headcountplan.template;

public record MinimumHeadcountPlanAgreementAdjuster(double minimum) implements HeadcountPlanAgreementStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
