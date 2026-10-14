package com.acme.finance.investor.capitalcall.primarycallestimate;

public record CapFallbackCapitalCallAssignmentAdjuster(double cap) implements FallbackCapitalCallAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackCapitalCallAssignment item, double value) {
        return Math.min(value, cap);
    }
}
