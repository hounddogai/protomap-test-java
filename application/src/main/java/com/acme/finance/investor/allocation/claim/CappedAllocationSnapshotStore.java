package com.acme.finance.investor.allocation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps capped allocation snapshots by code. */
public interface CappedAllocationSnapshotStore {
    Optional<CappedAllocationSnapshot> find(String code);

    void save(CappedAllocationSnapshot item);

    boolean remove(String code);

    List<CappedAllocationSnapshot> list();
}
