package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackCapitalCallAssignmentEngines {
    private FallbackCapitalCallAssignmentEngines() {}

    public static FallbackCapitalCallAssignmentEngine defaultFallbackCapitalCallAssignmentEngine(Registry flags) {
        return new FallbackCapitalCallAssignmentEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackCapitalCallAssignmentAdjuster(28.8),
                        new TieredFallbackCapitalCallAssignmentAdjuster(
                                new ArrayList<>(List.of(1570.0, 4716.0)),
                                new ArrayList<>(List.of(1.1, 1.19))),
                        new FlaggedFallbackCapitalCallAssignmentAdjuster(
                                flags,
                                "fallback-capital-call-assignment-seasonal",
                                8.3),
                        new TitleFallbackCapitalCallAssignmentAdjuster(new HashMap<>(Map.of("retail", 0.95, "online", 1.36))),
                        new CapFallbackCapitalCallAssignmentAdjuster(30399.0))),
                new ArrayList<>(),
                0.0,
                83715.0);
    }
}
