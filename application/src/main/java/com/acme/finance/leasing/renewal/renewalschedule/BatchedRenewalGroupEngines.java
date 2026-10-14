package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public final class BatchedRenewalGroupEngines {
    private BatchedRenewalGroupEngines() {}

    public static BatchedRenewalGroupEngine defaultBatchedRenewalGroupEngine() {
        return new BatchedRenewalGroupEngine(
                new ArrayList<>(List.of(
                        new TieredBatchedRenewalGroupAdjuster(
                                new ArrayList<>(List.of(2127.0, 9496.0)),
                                new ArrayList<>(List.of(0.91, 1.13))),
                        new MinimumBatchedRenewalGroupAdjuster(11.4),
                        new BatchedRenewalGroupApprovalLimitOffsetAdjuster(0.08))),
                new ArrayList<>(),
                0.8,
                4004.6);
    }
}
