package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps global spend limit records by code. */
public interface GlobalSpendLimitRecordStore {
    Optional<GlobalSpendLimitRecord> find(String code);

    void save(GlobalSpendLimitRecord item);

    boolean remove(String code);

    List<GlobalSpendLimitRecord> list();
}
