package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverBaselineEngines {
    private DriverBaselineEngines() {}

    public static DriverBaselineEngine defaultDriverBaselineEngine() {
        return new DriverBaselineEngine(
                new ArrayList<>(List.of(
                        new RoundingDriverBaselineAdjuster(0.05),
                        new TitleDriverBaselineAdjuster(new HashMap<>(Map.of("east", 0.73, "central", 1.0, "north", 1.27))),
                        new PercentDriverBaselineAdjuster(-17.3),
                        new CapDriverBaselineAdjuster(33080.0))),
                new ArrayList<>(),
                1.5,
                58408.6);
    }
}
