package com.acme.finance.regreport.filing.template;

import java.util.List;
import java.util.Optional;

/** Keeps weighted filing snapshots by code. */
public interface WeightedFilingSnapshotStore {
    Optional<WeightedFilingSnapshot> find(String code);

    void save(WeightedFilingSnapshot item);

    boolean remove(String code);

    List<WeightedFilingSnapshot> list();
}
