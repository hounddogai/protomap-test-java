package com.acme.finance.taxops.taxreturn.plan;

public record PercentTaxReturnPlanAdjuster(double percent) implements TaxReturnPlanFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
