package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NexusScoreEngines {
    private NexusScoreEngines() {}

    public static NexusScoreEngine defaultNexusScoreEngine(Registry flags) {
        return new NexusScoreEngine(
                new ArrayList<>(List.of(
                        new FlaggedNexusScoreAdjuster(flags, "nexus-score-rolling", 2.1),
                        new NexusScoreMarginOffsetAdjuster(0.48),
                        new TieredNexusScoreAdjuster(
                                new ArrayList<>(List.of(1836.0, 3043.0, 5185.0, 9329.0)),
                                new ArrayList<>(List.of(1.04, 0.84, 0.87, 1.2))),
                        new CapNexusScoreAdjuster(31991.0),
                        new RoundingNexusScoreAdjuster(0.05))),
                new ArrayList<>(),
                4.7,
                38294.5);
    }
}
