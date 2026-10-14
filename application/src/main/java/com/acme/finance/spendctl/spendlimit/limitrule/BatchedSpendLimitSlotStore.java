package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.List;
import java.util.Optional;

/** Keeps batched spend limit slots by code. */
public interface BatchedSpendLimitSlotStore {
    Optional<BatchedSpendLimitSlot> find(String code);

    void save(BatchedSpendLimitSlot item);

    boolean remove(String code);

    List<BatchedSpendLimitSlot> list();
}
