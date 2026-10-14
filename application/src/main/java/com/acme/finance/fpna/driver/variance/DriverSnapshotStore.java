package com.acme.finance.fpna.driver.variance;

import java.util.List;
import java.util.Optional;

/** Keeps driver snapshots by code. */
public interface DriverSnapshotStore {
    Optional<DriverSnapshot> find(String code);

    void save(DriverSnapshot item);

    boolean remove(String code);

    List<DriverSnapshot> list();
}
