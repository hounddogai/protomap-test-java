package com.acme.finance.credit.limitbreach.preference;

import java.util.List;
import java.util.Optional;

/** Keeps regional limit breach snapshots by code. */
public interface RegionalLimitBreachSnapshotStore {
    Optional<RegionalLimitBreachSnapshot> find(String code);

    void save(RegionalLimitBreachSnapshot item);

    boolean remove(String code);

    List<RegionalLimitBreachSnapshot> list();
}
