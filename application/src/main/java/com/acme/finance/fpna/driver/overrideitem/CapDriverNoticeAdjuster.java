package com.acme.finance.fpna.driver.overrideitem;

public record CapDriverNoticeAdjuster(double cap) implements DriverNoticeModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverNotice item, double value) {
        return Math.min(value, cap);
    }
}
