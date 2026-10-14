package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedEliminationClaimEngines {
    private CappedEliminationClaimEngines() {}

    public static CappedEliminationClaimEngine defaultCappedEliminationClaimEngine(Registry flags) {
        return new CappedEliminationClaimEngine(
                new ArrayList<>(List.of(
                        new PercentCappedEliminationClaimAdjuster(-18.7),
                        new TitleCappedEliminationClaimAdjuster(new HashMap<>(Map.of("retail", 1.05))),
                        new FlaggedCappedEliminationClaimAdjuster(flags, "capped-elimination-claim-rolling", 10.0),
                        new CappedEliminationClaimRevisionOffsetAdjuster(0.92),
                        new RoundingCappedEliminationClaimAdjuster(1.0))),
                new ArrayList<>(),
                2.9,
                81377.0);
    }
}
