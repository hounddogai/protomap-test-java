package com.acme.finance.fpna.driver.summary;

public record PercentGlobalDriverExceptionAdjuster(double percent) implements GlobalDriverExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalDriverException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
