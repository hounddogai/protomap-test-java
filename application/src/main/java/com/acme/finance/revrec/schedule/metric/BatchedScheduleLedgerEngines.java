package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedScheduleLedgerEngines {
    private BatchedScheduleLedgerEngines() {}

    public static BatchedScheduleLedgerEngine defaultBatchedScheduleLedgerEngine(Registry flags) {
        return new BatchedScheduleLedgerEngine(
                new ArrayList<>(List.of(
                        new FlaggedBatchedScheduleLedgerAdjuster(flags, "batched-schedule-ledger-lenient", -7.4),
                        new CountryBatchedScheduleLedgerAdjuster(new HashMap<>(Map.of("online", 0.77))),
                        new RoundingBatchedScheduleLedgerAdjuster(0.5),
                        new PercentBatchedScheduleLedgerAdjuster(3.0),
                        new TieredBatchedScheduleLedgerAdjuster(
                                new ArrayList<>(List.of(2050.0, 3330.0, 8513.0, 9456.0)),
                                new ArrayList<>(List.of(1.08, 1.17, 1.17, 1.02))))),
                new ArrayList<>(),
                0.2,
                18235.3);
    }
}
