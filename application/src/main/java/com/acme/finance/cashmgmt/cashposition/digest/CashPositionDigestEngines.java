package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionDigestEngines {
    private CashPositionDigestEngines() {}

    public static CashPositionDigestEngine defaultCashPositionDigestEngine(Registry flags) {
        return new CashPositionDigestEngine(
                new ArrayList<>(List.of(
                        new RoundingCashPositionDigestAdjuster(0.25),
                        new MinimumCashPositionDigestAdjuster(42.2),
                        new FlaggedCashPositionDigestAdjuster(flags, "cash-position-digest-tiered", -1.1))),
                new ArrayList<>(),
                2.4,
                57524.5);
    }
}
