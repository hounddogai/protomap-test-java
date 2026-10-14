package com.acme.finance.leasing.rightofuse.budget;

public record CapTieredRightOfUseBudgetAdjuster(double cap) implements TieredRightOfUseBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredRightOfUseBudget item, double value) {
        return Math.min(value, cap);
    }
}
