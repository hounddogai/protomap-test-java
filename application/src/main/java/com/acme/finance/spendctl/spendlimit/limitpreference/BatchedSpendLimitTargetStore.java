package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.List;
import java.util.Optional;

/** Keeps batched spend limit targets by code. */
public interface BatchedSpendLimitTargetStore {
    Optional<BatchedSpendLimitTarget> find(String code);

    void save(BatchedSpendLimitTarget item);

    boolean remove(String code);

    List<BatchedSpendLimitTarget> list();
}
