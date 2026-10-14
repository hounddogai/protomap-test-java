package com.acme.finance.fpna.headcountplan.template;

public record HeadcountPlanAgreementWeightOffsetAdjuster(double weight) implements HeadcountPlanAgreementStep {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanAgreement item, double value) {
        return value + item.getWeight() * weight;
    }
}
