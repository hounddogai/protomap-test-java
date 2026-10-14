package com.acme.finance.fpna.planversion.preference;

public record PlanVersionRuleInterestRateOffsetAdjuster(double weight) implements PlanVersionRuleStep {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(PlanVersionRule item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
