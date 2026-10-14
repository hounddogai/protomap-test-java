package com.acme.finance.leasing.lease.budget;

public record CapPrimaryLeaseBudgetAdjuster(double cap) implements PrimaryLeaseBudgetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryLeaseBudget item, double value) {
        return Math.min(value, cap);
    }
}
