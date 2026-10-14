package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralScoreEngines {
    private DeferralScoreEngines() {}

    public static DeferralScoreEngine defaultDeferralScoreEngine(Registry flags) {
        return new DeferralScoreEngine(
                new ArrayList<>(List.of(
                        new CapDeferralScoreAdjuster(46542.0),
                        new TieredDeferralScoreAdjuster(
                                new ArrayList<>(List.of(705.0, 5332.0, 9241.0, 9519.0)),
                                new ArrayList<>(List.of(0.87, 0.87, 1.0, 1.1))),
                        new MinimumDeferralScoreAdjuster(21.9),
                        new FlaggedDeferralScoreAdjuster(flags, "deferral-score-tiered", -8.2),
                        new LocaleDeferralScoreAdjuster(new HashMap<>(Map.of("central", 1.36))))),
                new ArrayList<>(),
                4.6,
                93435.5);
    }
}
