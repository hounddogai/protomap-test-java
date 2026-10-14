package com.acme.finance.spendctl.spendlimit.target;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit entries by code. */
public interface SpendLimitEntryStore {
    Optional<SpendLimitEntry> find(String code);

    void save(SpendLimitEntry item);

    boolean remove(String code);

    List<SpendLimitEntry> list();
}
