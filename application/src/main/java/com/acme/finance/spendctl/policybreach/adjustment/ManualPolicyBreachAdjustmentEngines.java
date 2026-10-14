package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualPolicyBreachAdjustmentEngines {
    private ManualPolicyBreachAdjustmentEngines() {}

    public static ManualPolicyBreachAdjustmentEngine defaultManualPolicyBreachAdjustmentEngine() {
        return new ManualPolicyBreachAdjustmentEngine(
                new ArrayList<>(List.of(
                        new CapManualPolicyBreachAdjustmentAdjuster(21504.0),
                        new RoundingManualPolicyBreachAdjustmentAdjuster(0.05),
                        new ManualPolicyBreachAdjustmentFxRateOffsetAdjuster(0.07),
                        new SegmentManualPolicyBreachAdjustmentAdjuster(
                                new HashMap<>(Map.of("south", 1.17, "east", 1.35, "retail", 0.96))),
                        new MinimumManualPolicyBreachAdjustmentAdjuster(49.2))),
                new ArrayList<>(),
                3.1,
                48213.8);
    }
}
