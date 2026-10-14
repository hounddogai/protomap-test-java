package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepDraftEngines {
    private SweepDraftEngines() {}

    public static SweepDraftEngine defaultSweepDraftEngine(Registry flags) {
        return new SweepDraftEngine(
                new ArrayList<>(List.of(
                        new SweepDraftTenorDaysOffsetAdjuster(1.46),
                        new TitleSweepDraftAdjuster(new HashMap<>(Map.of("west", 1.3, "north", 1.26))),
                        new MinimumSweepDraftAdjuster(37.1),
                        new CapSweepDraftAdjuster(26976.0),
                        new FlaggedSweepDraftAdjuster(flags, "sweep-draft-rolling", 8.5),
                        new TieredSweepDraftAdjuster(
                                new ArrayList<>(List.of(1281.0, 3028.0, 4882.0, 7838.0)),
                                new ArrayList<>(List.of(1.06, 0.84, 0.86, 0.98))))),
                new ArrayList<>(),
                0.7,
                53230.9);
    }
}
