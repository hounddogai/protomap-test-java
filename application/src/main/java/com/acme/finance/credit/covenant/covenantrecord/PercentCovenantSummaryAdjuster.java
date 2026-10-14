package com.acme.finance.credit.covenant.covenantrecord;

public record PercentCovenantSummaryAdjuster(double percent) implements CovenantSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
