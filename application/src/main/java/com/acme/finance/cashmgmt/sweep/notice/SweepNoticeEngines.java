package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepNoticeEngines {
    private SweepNoticeEngines() {}

    public static SweepNoticeEngine defaultSweepNoticeEngine() {
        return new SweepNoticeEngine(
                new ArrayList<>(List.of(
                        new LabelSweepNoticeAdjuster(new HashMap<>(Map.of("north", 0.86, "west", 1.16))),
                        new PercentSweepNoticeAdjuster(-24.8),
                        new TieredSweepNoticeAdjuster(
                                new ArrayList<>(List.of(4111.0, 8248.0)),
                                new ArrayList<>(List.of(0.9, 0.93))))),
                new ArrayList<>(),
                0.2,
                3921.6);
    }
}
