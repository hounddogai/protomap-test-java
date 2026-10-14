package com.acme.finance.fpna.driver.overrideitem;

public record PercentDriverNoticeAdjuster(double percent) implements DriverNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DriverNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
