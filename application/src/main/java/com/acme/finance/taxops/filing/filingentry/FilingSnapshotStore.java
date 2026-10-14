package com.acme.finance.taxops.filing.filingentry;

import java.util.List;
import java.util.Optional;

/** Keeps filing snapshots by code. */
public interface FilingSnapshotStore {
    Optional<FilingSnapshot> find(String code);

    void save(FilingSnapshot item);

    boolean remove(String code);

    List<FilingSnapshot> list();
}
