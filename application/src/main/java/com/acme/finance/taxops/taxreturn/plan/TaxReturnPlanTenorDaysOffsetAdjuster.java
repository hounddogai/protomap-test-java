package com.acme.finance.taxops.taxreturn.plan;

public record TaxReturnPlanTenorDaysOffsetAdjuster(double weight) implements TaxReturnPlanFactor {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(TaxReturnPlan item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
