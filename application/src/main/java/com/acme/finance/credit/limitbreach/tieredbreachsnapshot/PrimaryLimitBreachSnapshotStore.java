package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps primary limit breach snapshots by code. */
public interface PrimaryLimitBreachSnapshotStore {
    Optional<PrimaryLimitBreachSnapshot> find(String code);

    void save(PrimaryLimitBreachSnapshot item);

    boolean remove(String code);

    List<PrimaryLimitBreachSnapshot> list();
}
