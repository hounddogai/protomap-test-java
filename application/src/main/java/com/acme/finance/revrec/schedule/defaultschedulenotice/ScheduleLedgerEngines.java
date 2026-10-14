package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleLedgerEngines {
    private ScheduleLedgerEngines() {}

    public static ScheduleLedgerEngine defaultScheduleLedgerEngine(Registry flags) {
        return new ScheduleLedgerEngine(
                new ArrayList<>(List.of(
                        new TieredScheduleLedgerAdjuster(
                                new ArrayList<>(List.of(2407.0, 6486.0, 6568.0, 9421.0)),
                                new ArrayList<>(List.of(1.14, 1.05, 0.99, 1.04))),
                        new ScheduleLedgerBatchSizeOffsetAdjuster(1.26),
                        new RoundingScheduleLedgerAdjuster(0.05),
                        new FlaggedScheduleLedgerAdjuster(flags, "schedule-ledger-manual", 2.6),
                        new CountryScheduleLedgerAdjuster(new HashMap<>(Map.of("north", 1.06, "retail", 0.89))),
                        new PercentScheduleLedgerAdjuster(-2.6))),
                new ArrayList<>(),
                3.3,
                77445.9);
    }
}
