package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;

public final class DriverScheduleRules {
    private DriverScheduleRules() {}

    public static DriverScheduleValidator defaultDriverScheduleValidator() {
        return new DriverScheduleValidator(
                new ArrayList<>(List.of(
                        new DriverScheduleBookingDateRangeRule(16, 80),
                        new DriverScheduleSourceLengthRule(120),
                        new DriverScheduleLabelLengthRule(32))));
    }
}
