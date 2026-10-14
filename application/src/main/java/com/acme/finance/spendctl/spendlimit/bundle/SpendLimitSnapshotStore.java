package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit snapshots by code. */
public interface SpendLimitSnapshotStore {
    Optional<SpendLimitSnapshot> find(String code);

    void save(SpendLimitSnapshot item);

    boolean remove(String code);

    List<SpendLimitSnapshot> list();
}
