package com.acme.finance.credit.covenant.rollup;

public record CovenantPlanCeilingOffsetAdjuster(double weight) implements CovenantPlanAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(CovenantPlan item, double value) {
        return value + item.getCeiling() * weight;
    }
}
