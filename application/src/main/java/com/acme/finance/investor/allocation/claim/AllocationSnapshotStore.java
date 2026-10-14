package com.acme.finance.investor.allocation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps allocation snapshots by code. */
public interface AllocationSnapshotStore {
    Optional<AllocationSnapshot> find(String code);

    void save(AllocationSnapshot item);

    boolean remove(String code);

    List<AllocationSnapshot> list();
}
