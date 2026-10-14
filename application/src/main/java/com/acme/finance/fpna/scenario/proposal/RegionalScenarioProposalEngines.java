package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalScenarioProposalEngines {
    private RegionalScenarioProposalEngines() {}

    public static RegionalScenarioProposalEngine defaultRegionalScenarioProposalEngine(Registry flags) {
        return new RegionalScenarioProposalEngine(
                new ArrayList<>(List.of(
                        new RegionalScenarioProposalCapacityOffsetAdjuster(1.93),
                        new RoundingRegionalScenarioProposalAdjuster(0.05),
                        new TieredRegionalScenarioProposalAdjuster(
                                new ArrayList<>(List.of(1017.0, 2372.0, 8433.0)),
                                new ArrayList<>(List.of(0.82, 0.87, 0.91))),
                        new FlaggedRegionalScenarioProposalAdjuster(flags, "regional-scenario-proposal-batched", 3.4))),
                new ArrayList<>(),
                1.0,
                73945.9);
    }
}
