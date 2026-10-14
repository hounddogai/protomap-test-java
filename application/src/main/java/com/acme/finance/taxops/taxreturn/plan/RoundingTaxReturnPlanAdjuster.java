package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxReturnPlanAdjuster(double step) implements TaxReturnPlanFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxReturnPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
