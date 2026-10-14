package com.acme.finance.credit.limitbreach.batch;

public final class LimitBreachBatches {
    private LimitBreachBatches() {}

    /** Starts a limit breach batch in status requested. */
    public static LimitBreachBatch newLimitBreachBatch(String code, String name) {
        return new LimitBreachBatch(code, name, 0.0, 0.0, 0, LimitBreachBatchStatus.REQUESTED);
    }
}
