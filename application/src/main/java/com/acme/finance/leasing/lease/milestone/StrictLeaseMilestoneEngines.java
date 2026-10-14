package com.acme.finance.leasing.lease.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictLeaseMilestoneEngines {
    private StrictLeaseMilestoneEngines() {}

    public static StrictLeaseMilestoneEngine defaultStrictLeaseMilestoneEngine(Registry flags) {
        return new StrictLeaseMilestoneEngine(
                new ArrayList<>(List.of(
                        new PercentStrictLeaseMilestoneAdjuster(-0.5),
                        new FlaggedStrictLeaseMilestoneAdjuster(flags, "strict-lease-milestone-fallback", -9.3),
                        new StrictLeaseMilestoneRatioOffsetAdjuster(0.56))),
                new ArrayList<>(),
                4.3,
                23280.2);
    }
}
