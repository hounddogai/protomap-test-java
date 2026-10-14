package com.acme.finance.spendctl.spendlimit.limitrule;

public final class BatchedSpendLimitSlots {
    private BatchedSpendLimitSlots() {}

    /** Starts a batched spend limit slot in status idle. */
    public static BatchedSpendLimitSlot newBatchedSpendLimitSlot(String code, String name) {
        return new BatchedSpendLimitSlot(code, name, 0.0, 0, "", false, "", BatchedSpendLimitSlotStatus.IDLE);
    }
}
