package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public final class AllocationNoticeEngines {
    private AllocationNoticeEngines() {}

    public static AllocationNoticeEngine defaultAllocationNoticeEngine() {
        return new AllocationNoticeEngine(
                new ArrayList<>(List.of(
                        new TieredAllocationNoticeAdjuster(
                                new ArrayList<>(List.of(4881.0, 5275.0, 8965.0)),
                                new ArrayList<>(List.of(0.89, 1.13, 1.14))),
                        new MinimumAllocationNoticeAdjuster(30.2),
                        new AllocationNoticeBookingDateOffsetAdjuster(1.76))),
                new ArrayList<>(),
                1.9,
                95498.1);
    }
}
