package com.acme.finance.regreport.template.assignment;

public final class BatchedTemplateCycles {
    private BatchedTemplateCycles() {}

    /** Starts a batched template cycle in status idle. */
    public static BatchedTemplateCycle newBatchedTemplateCycle(String code, String title) {
        return new BatchedTemplateCycle(
                code,
                title,
                0,
                0,
                "",
                0.0,
                "",
                0,
                "",
                "",
                false,
                BatchedTemplateCycleStatus.IDLE);
    }
}
