package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WithholdingTargetEngines {
    private WithholdingTargetEngines() {}

    public static WithholdingTargetEngine defaultWithholdingTargetEngine(Registry flags) {
        return new WithholdingTargetEngine(
                new ArrayList<>(List.of(
                        new MinimumWithholdingTargetAdjuster(25.4),
                        new FlaggedWithholdingTargetAdjuster(flags, "withholding-target-global", 2.4),
                        new WithholdingTargetWindowDaysOffsetAdjuster(0.29))),
                new ArrayList<>(),
                1.5,
                78783.8);
    }
}
