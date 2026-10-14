package com.acme.finance.spendctl.spendlimit.limitrule;

/** One step of the batched spend limit slot calculation. */
public interface BatchedSpendLimitSlotFactor {
    String describe();

    double adjust(BatchedSpendLimitSlot item, double value);
}
