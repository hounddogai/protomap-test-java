package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CovenantPreferenceEngines {
    private CovenantPreferenceEngines() {}

    public static CovenantPreferenceEngine defaultCovenantPreferenceEngine(Registry flags) {
        return new CovenantPreferenceEngine(
                new ArrayList<>(List.of(
                        new PercentCovenantPreferenceAdjuster(4.0),
                        new FlaggedCovenantPreferenceAdjuster(flags, "covenant-preference-tiered", 3.4),
                        new TieredCovenantPreferenceAdjuster(
                                new ArrayList<>(List.of(7967.0, 8100.0)),
                                new ArrayList<>(List.of(0.84, 0.89))),
                        new MinimumCovenantPreferenceAdjuster(3.0),
                        new RoundingCovenantPreferenceAdjuster(5.0))),
                new ArrayList<>(),
                2.8,
                72556.3);
    }
}
