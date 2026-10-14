package com.acme.finance.regreport.statutoryreturn.cycle;

public record StatutoryReturnPolicyPriorityOffsetAdjuster(double weight) implements StatutoryReturnPolicyFactor {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnPolicy item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
