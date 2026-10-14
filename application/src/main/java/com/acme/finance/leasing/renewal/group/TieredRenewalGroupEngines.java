package com.acme.finance.leasing.renewal.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredRenewalGroupEngines {
    private TieredRenewalGroupEngines() {}

    public static TieredRenewalGroupEngine defaultTieredRenewalGroupEngine() {
        return new TieredRenewalGroupEngine(
                new ArrayList<>(List.of(
                        new TieredTieredRenewalGroupAdjuster(
                                new ArrayList<>(List.of(2347.0, 5361.0)),
                                new ArrayList<>(List.of(0.81, 0.92))),
                        new RoundingTieredRenewalGroupAdjuster(0.25),
                        new TitleTieredRenewalGroupAdjuster(new HashMap<>(Map.of("west", 1.0, "central", 0.82))))),
                new ArrayList<>(),
                3.6,
                66252.8);
    }
}
