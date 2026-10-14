package com.acme.finance.credit.limitbreach.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach snapshots by code. */
public interface LimitBreachSnapshotStore {
    Optional<LimitBreachSnapshot> find(String code);

    void save(LimitBreachSnapshot item);

    boolean remove(String code);

    List<LimitBreachSnapshot> list();
}
