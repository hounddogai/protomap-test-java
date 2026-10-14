package com.acme.finance.closeops.consolidation.plan;

public record CapConsolidationPlanAdjuster(double cap) implements ConsolidationPlanStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationPlan item, double value) {
        return Math.min(value, cap);
    }
}
