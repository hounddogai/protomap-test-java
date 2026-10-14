package com.acme.finance.credit.covenant.covenantrecord;

public record CapCovenantSummaryAdjuster(double cap) implements CovenantSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CovenantSummary item, double value) {
        return Math.min(value, cap);
    }
}
