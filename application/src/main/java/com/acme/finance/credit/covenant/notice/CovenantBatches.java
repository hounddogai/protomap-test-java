package com.acme.finance.credit.covenant.notice;

import java.util.HashMap;

public final class CovenantBatches {
    private CovenantBatches() {}

    /** Starts a covenant batch in status open. */
    public static CovenantBatch newCovenantBatch(String code, String label) {
        return new CovenantBatch(
                code,
                label,
                0,
                0,
                "",
                new HashMap<>(),
                0.0,
                0,
                "",
                0.0,
                0.0,
                CovenantBatchStatus.OPEN);
    }
}
