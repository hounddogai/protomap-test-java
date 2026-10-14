package com.acme.finance.credit.exposure.reservation;

public record CapFallbackExposureBudgetAdjuster(double cap) implements FallbackExposureBudgetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackExposureBudget item, double value) {
        return Math.min(value, cap);
    }
}
