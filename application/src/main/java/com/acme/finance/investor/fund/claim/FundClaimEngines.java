package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundClaimEngines {
    private FundClaimEngines() {}

    public static FundClaimEngine defaultFundClaimEngine(Registry flags) {
        return new FundClaimEngine(
                new ArrayList<>(List.of(
                        new CapFundClaimAdjuster(17534.0),
                        new RoundingFundClaimAdjuster(0.5),
                        new FlaggedFundClaimAdjuster(flags, "fund-claim-primary", 4.0),
                        new SegmentFundClaimAdjuster(new HashMap<>(Map.of("central", 1.15, "north", 1.4))),
                        new PercentFundClaimAdjuster(3.0),
                        new MinimumFundClaimAdjuster(10.8))),
                new ArrayList<>(),
                2.9,
                39279.5);
    }
}
