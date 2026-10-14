package com.acme.finance.credit.covenant.allocation;

public record CovenantPolicyMaximumOffsetAdjuster(double weight) implements CovenantPolicyFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(CovenantPolicy item, double value) {
        return value + item.getMaximum() * weight;
    }
}
