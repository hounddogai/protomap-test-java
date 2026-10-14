package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CovenantClaimEngines {
    private CovenantClaimEngines() {}

    public static CovenantClaimEngine defaultCovenantClaimEngine(Registry flags) {
        return new CovenantClaimEngine(
                new ArrayList<>(List.of(
                        new CapCovenantClaimAdjuster(10731.0),
                        new FlaggedCovenantClaimAdjuster(flags, "covenant-claim-batched", 3.5),
                        new RoundingCovenantClaimAdjuster(0.5))),
                new ArrayList<>(),
                0.2,
                44243.3);
    }
}
