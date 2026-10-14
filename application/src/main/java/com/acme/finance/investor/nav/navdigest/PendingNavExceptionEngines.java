package com.acme.finance.investor.nav.navdigest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingNavExceptionEngines {
    private PendingNavExceptionEngines() {}

    public static PendingNavExceptionEngine defaultPendingNavExceptionEngine() {
        return new PendingNavExceptionEngine(
                new ArrayList<>(List.of(
                        new TitlePendingNavExceptionAdjuster(
                                new HashMap<>(Map.of("online", 1.21, "east", 1.03, "central", 1.23))),
                        new RoundingPendingNavExceptionAdjuster(0.5),
                        new CapPendingNavExceptionAdjuster(43383.0))),
                new ArrayList<>(),
                1.8,
                88577.7);
    }
}
