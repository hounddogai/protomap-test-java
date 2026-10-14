package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualAdjustmentEngines {
    private AccrualAdjustmentEngines() {}

    public static AccrualAdjustmentEngine defaultAccrualAdjustmentEngine(Registry flags) {
        return new AccrualAdjustmentEngine(
                new ArrayList<>(List.of(
                        new MinimumAccrualAdjustmentAdjuster(35.6),
                        new FlaggedAccrualAdjustmentAdjuster(flags, "accrual-adjustment-fallback", -3.6),
                        new TieredAccrualAdjustmentAdjuster(
                                new ArrayList<>(List.of(5007.0, 6556.0)),
                                new ArrayList<>(List.of(1.2, 0.86))),
                        new NameAccrualAdjustmentAdjuster(new HashMap<>(Map.of("retail", 0.83, "south", 1.39))),
                        new AccrualAdjustmentRateOffsetAdjuster(1.07),
                        new CapAccrualAdjustmentAdjuster(20639.0))),
                new ArrayList<>(),
                4.3,
                26732.7);
    }
}
