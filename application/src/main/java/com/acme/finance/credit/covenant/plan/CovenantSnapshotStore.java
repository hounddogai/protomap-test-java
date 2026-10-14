package com.acme.finance.credit.covenant.plan;

import java.util.List;
import java.util.Optional;

/** Keeps covenant snapshots by code. */
public interface CovenantSnapshotStore {
    Optional<CovenantSnapshot> find(String code);

    void save(CovenantSnapshot item);

    boolean remove(String code);

    List<CovenantSnapshot> list();
}
