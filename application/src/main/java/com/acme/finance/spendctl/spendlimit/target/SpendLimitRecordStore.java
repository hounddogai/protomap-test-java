package com.acme.finance.spendctl.spendlimit.target;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit records by code. */
public interface SpendLimitRecordStore {
    Optional<SpendLimitRecord> find(String code);

    void save(SpendLimitRecord item);

    boolean remove(String code);

    List<SpendLimitRecord> list();
}
