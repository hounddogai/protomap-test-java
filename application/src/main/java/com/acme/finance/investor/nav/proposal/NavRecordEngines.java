package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavRecordEngines {
    private NavRecordEngines() {}

    public static NavRecordEngine defaultNavRecordEngine() {
        return new NavRecordEngine(
                new ArrayList<>(List.of(
                        new PercentNavRecordAdjuster(-1.8),
                        new TieredNavRecordAdjuster(
                                new ArrayList<>(List.of(2346.0, 3336.0, 8720.0, 8986.0)),
                                new ArrayList<>(List.of(1.09, 1.02, 1.0, 0.92))),
                        new CapNavRecordAdjuster(46987.0),
                        new LabelNavRecordAdjuster(new HashMap<>(Map.of("retail", 0.95, "online", 0.87, "central", 1.37))),
                        new RoundingNavRecordAdjuster(1.0),
                        new NavRecordThresholdOffsetAdjuster(1.47))),
                new ArrayList<>(),
                3.5,
                77422.6);
    }
}
