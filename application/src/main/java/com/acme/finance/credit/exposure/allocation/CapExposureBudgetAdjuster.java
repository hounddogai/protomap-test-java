package com.acme.finance.credit.exposure.allocation;

public record CapExposureBudgetAdjuster(double cap) implements ExposureBudgetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureBudget item, double value) {
        return Math.min(value, cap);
    }
}
