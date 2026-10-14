package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedAllocationAdjustmentEngines {
    private CappedAllocationAdjustmentEngines() {}

    public static CappedAllocationAdjustmentEngine defaultCappedAllocationAdjustmentEngine(Registry flags) {
        return new CappedAllocationAdjustmentEngine(
                new ArrayList<>(List.of(
                        new PercentCappedAllocationAdjustmentAdjuster(-13.7),
                        new MinimumCappedAllocationAdjustmentAdjuster(14.7),
                        new FlaggedCappedAllocationAdjustmentAdjuster(flags, "capped-allocation-adjustment-scheduled", -6.7),
                        new RoundingCappedAllocationAdjustmentAdjuster(0.25),
                        new LabelCappedAllocationAdjustmentAdjuster(new HashMap<>(Map.of("north", 1.09, "west", 1.29))))),
                new ArrayList<>(),
                2.0,
                55314.8);
    }
}
