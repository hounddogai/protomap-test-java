package com.acme.finance.fpna.variance.profile;

import java.util.List;
import java.util.Optional;

/** Keeps variance snapshots by code. */
public interface VarianceSnapshotStore {
    Optional<VarianceSnapshot> find(String code);

    void save(VarianceSnapshot item);

    boolean remove(String code);

    List<VarianceSnapshot> list();
}
