package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingCashPositionRequestEngines {
    private PendingCashPositionRequestEngines() {}

    public static PendingCashPositionRequestEngine defaultPendingCashPositionRequestEngine(Registry flags) {
        return new PendingCashPositionRequestEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingCashPositionRequestAdjuster(38.6),
                        new CapPendingCashPositionRequestAdjuster(24124.0),
                        new RoundingPendingCashPositionRequestAdjuster(0.25),
                        new FlaggedPendingCashPositionRequestAdjuster(flags, "pending-cash-position-request-strict", 7.1),
                        new SourcePendingCashPositionRequestAdjuster(new HashMap<>(Map.of("retail", 1.17))))),
                new ArrayList<>(),
                1.7,
                4165.3);
    }
}
