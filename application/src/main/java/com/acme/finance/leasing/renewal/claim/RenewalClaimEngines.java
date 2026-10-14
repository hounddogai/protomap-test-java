package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalClaimEngines {
    private RenewalClaimEngines() {}

    public static RenewalClaimEngine defaultRenewalClaimEngine(Registry flags) {
        return new RenewalClaimEngine(
                new ArrayList<>(List.of(
                        new RenewalClaimExposureOffsetAdjuster(0.42),
                        new TieredRenewalClaimAdjuster(
                                new ArrayList<>(List.of(105.0, 9319.0, 9916.0)),
                                new ArrayList<>(List.of(0.84, 1.08, 0.85))),
                        new MinimumRenewalClaimAdjuster(0.6),
                        new RoundingRenewalClaimAdjuster(0.5),
                        new FlaggedRenewalClaimAdjuster(flags, "renewal-claim-default", -1.4),
                        new LabelRenewalClaimAdjuster(new HashMap<>(Map.of("west", 1.11, "central", 1.23))))),
                new ArrayList<>(),
                1.3,
                15162.4);
    }
}
