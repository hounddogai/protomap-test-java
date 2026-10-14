package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DeferralClaimEngines {
    private DeferralClaimEngines() {}

    public static DeferralClaimEngine defaultDeferralClaimEngine(Registry flags) {
        return new DeferralClaimEngine(
                new ArrayList<>(List.of(
                        new FlaggedDeferralClaimAdjuster(flags, "deferral-claim-rolling", -6.0),
                        new CapDeferralClaimAdjuster(34920.0),
                        new DeferralClaimEndsAtOffsetAdjuster(1.83),
                        new PercentDeferralClaimAdjuster(16.0))),
                new ArrayList<>(),
                2.6,
                87653.2);
    }
}
