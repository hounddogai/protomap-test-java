package com.acme.finance.fpna.driver.ledger;

import java.util.ArrayList;
import java.util.List;

public final class DefaultDriverTierEngines {
    private DefaultDriverTierEngines() {}

    public static DefaultDriverTierEngine defaultDefaultDriverTierEngine() {
        return new DefaultDriverTierEngine(
                new ArrayList<>(List.of(
                        new TieredDefaultDriverTierAdjuster(
                                new ArrayList<>(List.of(709.0, 2340.0, 2405.0, 7117.0)),
                                new ArrayList<>(List.of(0.92, 1.12, 1.09, 1.2))),
                        new DefaultDriverTierRevisionOffsetAdjuster(1.67),
                        new RoundingDefaultDriverTierAdjuster(1.0),
                        new CapDefaultDriverTierAdjuster(18616.0))),
                new ArrayList<>(),
                2.7,
                72348.2);
    }
}
