package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalGroupEngines {
    private RenewalGroupEngines() {}

    public static RenewalGroupEngine defaultRenewalGroupEngine() {
        return new RenewalGroupEngine(
                new ArrayList<>(List.of(
                        new RoundingRenewalGroupAdjuster(0.5),
                        new PercentRenewalGroupAdjuster(18.9),
                        new TieredRenewalGroupAdjuster(
                                new ArrayList<>(List.of(2052.0, 5361.0, 6672.0, 9606.0)),
                                new ArrayList<>(List.of(1.17, 0.99, 0.98, 1.0))),
                        new MinimumRenewalGroupAdjuster(19.5),
                        new TitleRenewalGroupAdjuster(new HashMap<>(Map.of("central", 0.71, "retail", 0.93))))),
                new ArrayList<>(),
                3.0,
                57172.9);
    }
}
