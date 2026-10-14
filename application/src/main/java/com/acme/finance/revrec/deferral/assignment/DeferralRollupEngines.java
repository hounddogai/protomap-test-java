package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralRollupEngines {
    private DeferralRollupEngines() {}

    public static DeferralRollupEngine defaultDeferralRollupEngine() {
        return new DeferralRollupEngine(
                new ArrayList<>(List.of(
                        new SegmentDeferralRollupAdjuster(new HashMap<>(Map.of("retail", 1.08))),
                        new DeferralRollupPrincipalOffsetAdjuster(0.7),
                        new MinimumDeferralRollupAdjuster(22.5))),
                new ArrayList<>(),
                0.5,
                71320.5);
    }
}
