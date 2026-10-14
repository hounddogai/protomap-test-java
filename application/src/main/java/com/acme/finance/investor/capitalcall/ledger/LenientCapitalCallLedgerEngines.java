package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientCapitalCallLedgerEngines {
    private LenientCapitalCallLedgerEngines() {}

    public static LenientCapitalCallLedgerEngine defaultLenientCapitalCallLedgerEngine(Registry flags) {
        return new LenientCapitalCallLedgerEngine(
                new ArrayList<>(List.of(
                        new LenientCapitalCallLedgerAmountOffsetAdjuster(1.76),
                        new MinimumLenientCapitalCallLedgerAdjuster(42.1),
                        new FlaggedLenientCapitalCallLedgerAdjuster(flags, "lenient-capital-call-ledger-lenient", -8.0))),
                new ArrayList<>(),
                2.8,
                83135.9);
    }
}
