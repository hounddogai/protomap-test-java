package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverNoticeEngines {
    private DriverNoticeEngines() {}

    public static DriverNoticeEngine defaultDriverNoticeEngine() {
        return new DriverNoticeEngine(
                new ArrayList<>(List.of(
                        new TieredDriverNoticeAdjuster(
                                new ArrayList<>(List.of(508.0, 1336.0, 3107.0, 6616.0)),
                                new ArrayList<>(List.of(1.12, 0.9, 1.19, 0.88))),
                        new PercentDriverNoticeAdjuster(14.2),
                        new CapDriverNoticeAdjuster(8280.0),
                        new UnitDriverNoticeAdjuster(new HashMap<>(Map.of("online", 0.89))))),
                new ArrayList<>(),
                4.9,
                35248.4);
    }
}
