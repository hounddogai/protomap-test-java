package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDriverScheduleAdjuster(
        Registry flags,
        String flag,
        double percent) implements DriverScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DriverSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
