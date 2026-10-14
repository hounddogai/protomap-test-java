package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepProposalEngines {
    private SweepProposalEngines() {}

    public static SweepProposalEngine defaultSweepProposalEngine() {
        return new SweepProposalEngine(
                new ArrayList<>(List.of(
                        new TieredSweepProposalAdjuster(
                                new ArrayList<>(List.of(587.0, 2920.0, 6002.0, 8427.0)),
                                new ArrayList<>(List.of(0.87, 1.19, 0.99, 1.15))),
                        new SweepProposalAmountOffsetAdjuster(0.61),
                        new TitleSweepProposalAdjuster(new HashMap<>(Map.of("north", 1.17))),
                        new MinimumSweepProposalAdjuster(4.5))),
                new ArrayList<>(),
                2.0,
                58664.0);
    }
}
