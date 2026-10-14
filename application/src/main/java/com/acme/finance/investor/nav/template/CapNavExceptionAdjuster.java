package com.acme.finance.investor.nav.template;

public record CapNavExceptionAdjuster(double cap) implements NavExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavException item, double value) {
        return Math.min(value, cap);
    }
}
