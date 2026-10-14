package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.List;

public final class TieredNavOverrideEngines {
    private TieredNavOverrideEngines() {}

    public static TieredNavOverrideEngine defaultTieredNavOverrideEngine() {
        return new TieredNavOverrideEngine(
                new ArrayList<>(List.of(
                        new RoundingTieredNavOverrideAdjuster(0.25),
                        new CapTieredNavOverrideAdjuster(40097.0),
                        new PercentTieredNavOverrideAdjuster(-13.0),
                        new TieredTieredNavOverrideAdjuster(
                                new ArrayList<>(List.of(3301.0, 5459.0, 6105.0)),
                                new ArrayList<>(List.of(0.89, 1.1, 1.05))),
                        new MinimumTieredNavOverrideAdjuster(24.2))),
                new ArrayList<>(),
                1.4,
                93083.6);
    }
}
