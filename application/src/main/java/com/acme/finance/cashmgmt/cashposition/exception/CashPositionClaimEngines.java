package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionClaimEngines {
    private CashPositionClaimEngines() {}

    public static CashPositionClaimEngine defaultCashPositionClaimEngine(Registry flags) {
        return new CashPositionClaimEngine(
                new ArrayList<>(List.of(
                        new RoundingCashPositionClaimAdjuster(0.25),
                        new TieredCashPositionClaimAdjuster(
                                new ArrayList<>(List.of(920.0, 4058.0, 5042.0, 9045.0)),
                                new ArrayList<>(List.of(1.06, 0.88, 1.04, 0.87))),
                        new FlaggedCashPositionClaimAdjuster(flags, "cash-position-claim-pending", 4.4),
                        new CashPositionClaimLimitOffsetAdjuster(0.46))),
                new ArrayList<>(),
                1.0,
                31278.8);
    }
}
