package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;

public final class DriverWindowEngines {
    private DriverWindowEngines() {}

    public static DriverWindowEngine defaultDriverWindowEngine() {
        return new DriverWindowEngine(
                new ArrayList<>(List.of(
                        new RoundingDriverWindowAdjuster(0.5),
                        new CapDriverWindowAdjuster(46000.0),
                        new DriverWindowBudgetOffsetAdjuster(0.35))),
                new ArrayList<>(),
                2.4,
                28845.1);
    }
}
