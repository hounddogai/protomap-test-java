package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledFilingLedgerEngines {
    private ScheduledFilingLedgerEngines() {}

    public static ScheduledFilingLedgerEngine defaultScheduledFilingLedgerEngine(Registry flags) {
        return new ScheduledFilingLedgerEngine(
                new ArrayList<>(List.of(
                        new RegionScheduledFilingLedgerAdjuster(
                                new HashMap<>(Map.of("north", 0.75, "east", 0.73, "central", 1.17))),
                        new CapScheduledFilingLedgerAdjuster(6475.0),
                        new FlaggedScheduledFilingLedgerAdjuster(flags, "scheduled-filing-ledger-lenient", 9.2),
                        new ScheduledFilingLedgerLimitOffsetAdjuster(0.06),
                        new TieredScheduledFilingLedgerAdjuster(
                                new ArrayList<>(List.of(1604.0, 5592.0, 6547.0, 8915.0)),
                                new ArrayList<>(List.of(1.02, 1.02, 0.98, 1.19))))),
                new ArrayList<>(),
                4.4,
                53250.6);
    }
}
