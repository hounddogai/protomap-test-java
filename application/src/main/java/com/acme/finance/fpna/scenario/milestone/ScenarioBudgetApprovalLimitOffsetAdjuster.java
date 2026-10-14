package com.acme.finance.fpna.scenario.milestone;

public record ScenarioBudgetApprovalLimitOffsetAdjuster(double weight) implements ScenarioBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(ScenarioBudget item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
