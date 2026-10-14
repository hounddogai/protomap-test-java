package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ManualNavRecordEngines {
    private ManualNavRecordEngines() {}

    public static ManualNavRecordEngine defaultManualNavRecordEngine() {
        return new ManualNavRecordEngine(
                new ArrayList<>(List.of(
                        new PercentManualNavRecordAdjuster(11.6),
                        new MinimumManualNavRecordAdjuster(14.6),
                        new TieredManualNavRecordAdjuster(
                                new ArrayList<>(List.of(1896.0, 3902.0)),
                                new ArrayList<>(List.of(1.06, 0.95))))),
                new ArrayList<>(),
                3.8,
                42842.6);
    }
}
