package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionProfileEngines {
    private CashPositionProfileEngines() {}

    public static CashPositionProfileEngine defaultCashPositionProfileEngine(Registry flags) {
        return new CashPositionProfileEngine(
                new ArrayList<>(List.of(
                        new FlaggedCashPositionProfileAdjuster(flags, "cash-position-profile-rolling", -1.5),
                        new TieredCashPositionProfileAdjuster(
                                new ArrayList<>(List.of(5890.0, 6525.0, 7292.0)),
                                new ArrayList<>(List.of(1.13, 0.9, 1.11))),
                        new CashPositionProfileMinimumOffsetAdjuster(1.37),
                        new CapCashPositionProfileAdjuster(32346.0))),
                new ArrayList<>(),
                3.3,
                87536.4);
    }
}
