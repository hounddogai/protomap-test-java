package com.acme.finance.closeops.consolidation.profile;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationProfileEngines {
    private ConsolidationProfileEngines() {}

    public static ConsolidationProfileEngine defaultConsolidationProfileEngine() {
        return new ConsolidationProfileEngine(
                new ArrayList<>(List.of(
                        new ConsolidationProfileRateOffsetAdjuster(0.83),
                        new MinimumConsolidationProfileAdjuster(49.1),
                        new PercentConsolidationProfileAdjuster(-17.0))),
                new ArrayList<>(),
                1.6,
                28638.6);
    }
}
