package com.acme.finance.taxops.taxlot.plan;

public record CapTaxLotPlanAdjuster(double cap) implements TaxLotPlanStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotPlan item, double value) {
        return Math.min(value, cap);
    }
}
