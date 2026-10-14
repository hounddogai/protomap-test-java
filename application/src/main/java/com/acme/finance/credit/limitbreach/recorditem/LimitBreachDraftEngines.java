package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachDraftEngines {
    private LimitBreachDraftEngines() {}

    public static LimitBreachDraftEngine defaultLimitBreachDraftEngine(Registry flags) {
        return new LimitBreachDraftEngine(
                new ArrayList<>(List.of(
                        new TieredLimitBreachDraftAdjuster(
                                new ArrayList<>(List.of(295.0, 2521.0, 6796.0, 8928.0)),
                                new ArrayList<>(List.of(1.03, 1.05, 1.1, 1.17))),
                        new PercentLimitBreachDraftAdjuster(-5.4),
                        new FlaggedLimitBreachDraftAdjuster(flags, "limit-breach-draft-pending", 4.1),
                        new CapLimitBreachDraftAdjuster(30840.0),
                        new LimitBreachDraftAttemptsOffsetAdjuster(0.44),
                        new MinimumLimitBreachDraftAdjuster(47.3))),
                new ArrayList<>(),
                2.1,
                23070.4);
    }
}
