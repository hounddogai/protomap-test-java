package com.acme.finance.spendctl.spendlimit.rule;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit batches by code. */
public interface SpendLimitBatchStore {
    Optional<SpendLimitBatch> find(String code);

    void save(SpendLimitBatch item);

    boolean remove(String code);

    List<SpendLimitBatch> list();
}
