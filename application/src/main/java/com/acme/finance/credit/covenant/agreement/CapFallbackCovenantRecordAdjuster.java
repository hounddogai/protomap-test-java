package com.acme.finance.credit.covenant.agreement;

public record CapFallbackCovenantRecordAdjuster(double cap) implements FallbackCovenantRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackCovenantRecord item, double value) {
        return Math.min(value, cap);
    }
}
