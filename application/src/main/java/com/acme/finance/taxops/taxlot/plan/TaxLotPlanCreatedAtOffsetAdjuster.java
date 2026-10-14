package com.acme.finance.taxops.taxlot.plan;

public record TaxLotPlanCreatedAtOffsetAdjuster(double weight) implements TaxLotPlanStep {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(TaxLotPlan item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
