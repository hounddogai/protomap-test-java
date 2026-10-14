package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationRecordEngines {
    private AllocationRecordEngines() {}

    public static AllocationRecordEngine defaultAllocationRecordEngine(Registry flags) {
        return new AllocationRecordEngine(
                new ArrayList<>(List.of(
                        new CapAllocationRecordAdjuster(33784.0),
                        new FlaggedAllocationRecordAdjuster(flags, "allocation-record-capped", -8.0),
                        new TieredAllocationRecordAdjuster(
                                new ArrayList<>(List.of(187.0, 7214.0, 8220.0)),
                                new ArrayList<>(List.of(1.2, 0.94, 0.81))),
                        new MinimumAllocationRecordAdjuster(19.9),
                        new PercentAllocationRecordAdjuster(23.2),
                        new AllocationRecordCreatedAtOffsetAdjuster(0.04))),
                new ArrayList<>(),
                2.9,
                36671.2);
    }
}
