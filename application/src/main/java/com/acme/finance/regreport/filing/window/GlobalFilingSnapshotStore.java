package com.acme.finance.regreport.filing.window;

import java.util.List;
import java.util.Optional;

/** Keeps global filing snapshots by code. */
public interface GlobalFilingSnapshotStore {
    Optional<GlobalFilingSnapshot> find(String code);

    void save(GlobalFilingSnapshot item);

    boolean remove(String code);

    List<GlobalFilingSnapshot> list();
}
