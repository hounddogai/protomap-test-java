package com.acme.finance.taxops.taxlot.bundle;

public record PercentFallbackTaxLotBudgetAdjuster(double percent) implements FallbackTaxLotBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackTaxLotBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
