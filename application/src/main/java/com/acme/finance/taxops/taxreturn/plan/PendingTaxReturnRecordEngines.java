package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingTaxReturnRecordEngines {
    private PendingTaxReturnRecordEngines() {}

    public static PendingTaxReturnRecordEngine defaultPendingTaxReturnRecordEngine() {
        return new PendingTaxReturnRecordEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingTaxReturnRecordAdjuster(0.25),
                        new PercentPendingTaxReturnRecordAdjuster(-3.1),
                        new PendingTaxReturnRecordAttemptsOffsetAdjuster(1.86),
                        new TitlePendingTaxReturnRecordAdjuster(
                                new HashMap<>(Map.of("central", 1.23, "east", 0.96, "online", 0.84))))),
                new ArrayList<>(),
                4.3,
                9729.7);
    }
}
