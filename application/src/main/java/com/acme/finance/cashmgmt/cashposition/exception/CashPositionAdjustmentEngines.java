package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionAdjustmentEngines {
    private CashPositionAdjustmentEngines() {}

    public static CashPositionAdjustmentEngine defaultCashPositionAdjustmentEngine(Registry flags) {
        return new CashPositionAdjustmentEngine(
                new ArrayList<>(List.of(
                        new MinimumCashPositionAdjustmentAdjuster(39.9),
                        new RoundingCashPositionAdjustmentAdjuster(0.05),
                        new FlaggedCashPositionAdjustmentAdjuster(flags, "cash-position-adjustment-scheduled", 2.2),
                        new PercentCashPositionAdjustmentAdjuster(-0.3))),
                new ArrayList<>(),
                2.6,
                26377.1);
    }
}
