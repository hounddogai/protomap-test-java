package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DeferralGroupEngines {
    private DeferralGroupEngines() {}

    public static DeferralGroupEngine defaultDeferralGroupEngine(Registry flags) {
        return new DeferralGroupEngine(
                new ArrayList<>(List.of(
                        new PercentDeferralGroupAdjuster(2.9),
                        new RoundingDeferralGroupAdjuster(5.0),
                        new FlaggedDeferralGroupAdjuster(flags, "deferral-group-scheduled", -5.1),
                        new MinimumDeferralGroupAdjuster(36.0),
                        new CapDeferralGroupAdjuster(11563.0))),
                new ArrayList<>(),
                0.8,
                46936.2);
    }
}
