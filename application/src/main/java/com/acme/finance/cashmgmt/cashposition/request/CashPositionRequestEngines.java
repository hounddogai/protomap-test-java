package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionRequestEngines {
    private CashPositionRequestEngines() {}

    public static CashPositionRequestEngine defaultCashPositionRequestEngine(Registry flags) {
        return new CashPositionRequestEngine(
                new ArrayList<>(List.of(
                        new MinimumCashPositionRequestAdjuster(16.1),
                        new RoundingCashPositionRequestAdjuster(0.5),
                        new TieredCashPositionRequestAdjuster(
                                new ArrayList<>(List.of(1892.0, 2411.0)),
                                new ArrayList<>(List.of(1.1, 0.93))),
                        new CapCashPositionRequestAdjuster(38352.0),
                        new CashPositionRequestBatchSizeOffsetAdjuster(1.3),
                        new FlaggedCashPositionRequestAdjuster(flags, "cash-position-request-adaptive", 3.9))),
                new ArrayList<>(),
                1.2,
                90886.2);
    }
}
