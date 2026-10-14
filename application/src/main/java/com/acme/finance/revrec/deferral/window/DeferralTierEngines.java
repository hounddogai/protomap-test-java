package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DeferralTierEngines {
    private DeferralTierEngines() {}

    public static DeferralTierEngine defaultDeferralTierEngine(Registry flags) {
        return new DeferralTierEngine(
                new ArrayList<>(List.of(
                        new PercentDeferralTierAdjuster(-5.1),
                        new FlaggedDeferralTierAdjuster(flags, "deferral-tier-default", -2.4),
                        new CapDeferralTierAdjuster(17963.0))),
                new ArrayList<>(),
                1.0,
                30454.1);
    }
}
