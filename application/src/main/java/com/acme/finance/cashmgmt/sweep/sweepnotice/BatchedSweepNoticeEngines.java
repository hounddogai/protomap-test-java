package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedSweepNoticeEngines {
    private BatchedSweepNoticeEngines() {}

    public static BatchedSweepNoticeEngine defaultBatchedSweepNoticeEngine(Registry flags) {
        return new BatchedSweepNoticeEngine(
                new ArrayList<>(List.of(
                        new NameBatchedSweepNoticeAdjuster(new HashMap<>(Map.of("central", 0.72, "online", 1.2))),
                        new CapBatchedSweepNoticeAdjuster(25189.0),
                        new PercentBatchedSweepNoticeAdjuster(13.8),
                        new FlaggedBatchedSweepNoticeAdjuster(flags, "batched-sweep-notice-weighted", -5.7))),
                new ArrayList<>(),
                4.7,
                68510.0);
    }
}
