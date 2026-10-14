package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedStatutoryReturnCycleEngines {
    private WeightedStatutoryReturnCycleEngines() {}

    public static WeightedStatutoryReturnCycleEngine defaultWeightedStatutoryReturnCycleEngine(Registry flags) {
        return new WeightedStatutoryReturnCycleEngine(
                new ArrayList<>(List.of(
                        new FlaggedWeightedStatutoryReturnCycleAdjuster(flags, "weighted-statutory-return-cycle-adaptive", -0.5),
                        new TieredWeightedStatutoryReturnCycleAdjuster(
                                new ArrayList<>(List.of(398.0, 971.0, 2044.0, 3002.0)),
                                new ArrayList<>(List.of(1.06, 1.0, 0.9, 0.92))),
                        new WeightedStatutoryReturnCycleVersionOffsetAdjuster(1.86))),
                new ArrayList<>(),
                4.0,
                67926.5);
    }
}
