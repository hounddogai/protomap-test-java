package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotPlanAdjuster(double step) implements TaxLotPlanStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
