package com.acme.finance.fpna.driver.request;

public record PercentDriverRequestAdjuster(double percent) implements DriverRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DriverRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
