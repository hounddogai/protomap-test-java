package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WithholdingCycleEngines {
    private WithholdingCycleEngines() {}

    public static WithholdingCycleEngine defaultWithholdingCycleEngine(Registry flags) {
        return new WithholdingCycleEngine(
                new ArrayList<>(List.of(
                        new PercentWithholdingCycleAdjuster(21.2),
                        new WithholdingCycleQuantityOffsetAdjuster(1.17),
                        new CapWithholdingCycleAdjuster(14025.0),
                        new FlaggedWithholdingCycleAdjuster(flags, "withholding-cycle-weighted", -8.1))),
                new ArrayList<>(),
                0.4,
                16324.1);
    }
}
