package com.acme.finance.fpna.headcountplan.template;

public record PercentHeadcountPlanAgreementAdjuster(double percent) implements HeadcountPlanAgreementStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
