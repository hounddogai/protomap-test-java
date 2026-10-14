package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;

public final class CapitalCallBatches {
    private CapitalCallBatches() {}

    /** Starts a capital call batch in status open. */
    public static CapitalCallBatch newCapitalCallBatch(String code, String title) {
        return new CapitalCallBatch(
                code,
                title,
                0,
                0,
                "",
                new ArrayList<>(),
                0,
                0.0,
                0,
                0,
                CapitalCallBatchStatus.OPEN);
    }
}
