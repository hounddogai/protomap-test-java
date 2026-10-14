package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class EliminationSlotEngines {
    private EliminationSlotEngines() {}

    public static EliminationSlotEngine defaultEliminationSlotEngine(Registry flags) {
        return new EliminationSlotEngine(
                new ArrayList<>(List.of(
                        new FlaggedEliminationSlotAdjuster(flags, "elimination-slot-strict", -0.2),
                        new MinimumEliminationSlotAdjuster(9.8),
                        new RoundingEliminationSlotAdjuster(5.0),
                        new EliminationSlotSequenceOffsetAdjuster(0.32))),
                new ArrayList<>(),
                5.0,
                6152.6);
    }
}
