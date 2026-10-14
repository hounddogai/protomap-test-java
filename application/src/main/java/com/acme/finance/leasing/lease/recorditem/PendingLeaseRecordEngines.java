package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingLeaseRecordEngines {
    private PendingLeaseRecordEngines() {}

    public static PendingLeaseRecordEngine defaultPendingLeaseRecordEngine(Registry flags) {
        return new PendingLeaseRecordEngine(
                new ArrayList<>(List.of(
                        new PendingLeaseRecordWindowDaysOffsetAdjuster(0.37),
                        new PercentPendingLeaseRecordAdjuster(4.1),
                        new MinimumPendingLeaseRecordAdjuster(19.6),
                        new CapPendingLeaseRecordAdjuster(47501.0),
                        new FlaggedPendingLeaseRecordAdjuster(flags, "pending-lease-record-adaptive", 2.7))),
                new ArrayList<>(),
                2.0,
                31033.1);
    }
}
