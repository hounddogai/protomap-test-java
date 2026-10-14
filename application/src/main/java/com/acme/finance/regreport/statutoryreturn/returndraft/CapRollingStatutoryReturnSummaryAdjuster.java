package com.acme.finance.regreport.statutoryreturn.returndraft;

public record CapRollingStatutoryReturnSummaryAdjuster(double cap) implements RollingStatutoryReturnSummaryFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingStatutoryReturnSummary item, double value) {
        return Math.min(value, cap);
    }
}
