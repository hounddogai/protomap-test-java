package com.acme.finance.credit.covenant.agreement;

public record PercentFallbackCovenantRecordAdjuster(double percent) implements FallbackCovenantRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackCovenantRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
