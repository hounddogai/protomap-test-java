package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps manual limit breach snapshots by code. */
public interface ManualLimitBreachSnapshotStore {
    Optional<ManualLimitBreachSnapshot> find(String code);

    void save(ManualLimitBreachSnapshot item);

    boolean remove(String code);

    List<ManualLimitBreachSnapshot> list();
}
