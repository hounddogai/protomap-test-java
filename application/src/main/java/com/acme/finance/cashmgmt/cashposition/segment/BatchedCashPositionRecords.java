package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;

public final class BatchedCashPositionRecords {
    private BatchedCashPositionRecords() {}

    /** Starts a batched cash position record in status draft. */
    public static BatchedCashPositionRecord newBatchedCashPositionRecord(String code, String title) {
        return new BatchedCashPositionRecord(
                code,
                title,
                0,
                new ArrayList<>(),
                "",
                "",
                "",
                BatchedCashPositionRecordStatus.DRAFT);
    }
}
