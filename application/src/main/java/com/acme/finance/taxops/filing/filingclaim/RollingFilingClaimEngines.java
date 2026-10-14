package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingFilingClaimEngines {
    private RollingFilingClaimEngines() {}

    public static RollingFilingClaimEngine defaultRollingFilingClaimEngine(Registry flags) {
        return new RollingFilingClaimEngine(
                new ArrayList<>(List.of(
                        new RollingFilingClaimExpiresAtOffsetAdjuster(1.81),
                        new PercentRollingFilingClaimAdjuster(12.1),
                        new RoundingRollingFilingClaimAdjuster(0.1),
                        new MinimumRollingFilingClaimAdjuster(21.4),
                        new FlaggedRollingFilingClaimAdjuster(flags, "rolling-filing-claim-seasonal", 5.9),
                        new CapRollingFilingClaimAdjuster(18152.0))),
                new ArrayList<>(),
                3.1,
                43300.7);
    }
}
