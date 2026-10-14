package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedScenarioSummaryEngines {
    private CappedScenarioSummaryEngines() {}

    public static CappedScenarioSummaryEngine defaultCappedScenarioSummaryEngine(Registry flags) {
        return new CappedScenarioSummaryEngine(
                new ArrayList<>(List.of(
                        new CappedScenarioSummaryRetriesOffsetAdjuster(1.03),
                        new PercentCappedScenarioSummaryAdjuster(6.9),
                        new CapCappedScenarioSummaryAdjuster(47843.0),
                        new ChannelCappedScenarioSummaryAdjuster(new HashMap<>(Map.of("online", 1.3, "west", 1.24))),
                        new FlaggedCappedScenarioSummaryAdjuster(flags, "capped-scenario-summary-lenient", 7.3))),
                new ArrayList<>(),
                1.2,
                25535.4);
    }
}
