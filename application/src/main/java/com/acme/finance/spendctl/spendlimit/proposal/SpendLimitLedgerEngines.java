package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitLedgerEngines {
    private SpendLimitLedgerEngines() {}

    public static SpendLimitLedgerEngine defaultSpendLimitLedgerEngine(Registry flags) {
        return new SpendLimitLedgerEngine(
                new ArrayList<>(List.of(
                        new CapSpendLimitLedgerAdjuster(48720.0),
                        new TieredSpendLimitLedgerAdjuster(
                                new ArrayList<>(List.of(2097.0, 3693.0, 5378.0, 8268.0)),
                                new ArrayList<>(List.of(1.17, 1.12, 1.02, 0.98))),
                        new FlaggedSpendLimitLedgerAdjuster(flags, "spend-limit-ledger-seasonal", -7.4),
                        new SourceSpendLimitLedgerAdjuster(new HashMap<>(Map.of("central", 1.2, "north", 0.83, "south", 1.3))))),
                new ArrayList<>(),
                2.0,
                52155.6);
    }
}
