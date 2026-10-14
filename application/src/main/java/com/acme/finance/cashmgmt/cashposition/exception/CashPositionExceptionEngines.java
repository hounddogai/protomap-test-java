package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionExceptionEngines {
    private CashPositionExceptionEngines() {}

    public static CashPositionExceptionEngine defaultCashPositionExceptionEngine(Registry flags) {
        return new CashPositionExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedCashPositionExceptionAdjuster(flags, "cash-position-exception-global", -2.1),
                        new RoundingCashPositionExceptionAdjuster(0.5),
                        new ChannelCashPositionExceptionAdjuster(new HashMap<>(Map.of("online", 1.26))))),
                new ArrayList<>(),
                4.1,
                27951.6);
    }
}
