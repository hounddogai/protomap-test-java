package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualExposurePolicyEngines {
    private ManualExposurePolicyEngines() {}

    public static ManualExposurePolicyEngine defaultManualExposurePolicyEngine() {
        return new ManualExposurePolicyEngine(
                new ArrayList<>(List.of(
                        new SegmentManualExposurePolicyAdjuster(new HashMap<>(Map.of("west", 1.17))),
                        new TieredManualExposurePolicyAdjuster(
                                new ArrayList<>(List.of(3874.0, 6738.0)),
                                new ArrayList<>(List.of(1.18, 1.16))),
                        new CapManualExposurePolicyAdjuster(31917.0))),
                new ArrayList<>(),
                3.8,
                74457.6);
    }
}
