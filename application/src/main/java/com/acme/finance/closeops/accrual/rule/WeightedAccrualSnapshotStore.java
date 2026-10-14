package com.acme.finance.closeops.accrual.rule;

import java.util.List;
import java.util.Optional;

/** Keeps weighted accrual snapshots by code. */
public interface WeightedAccrualSnapshotStore {
    Optional<WeightedAccrualSnapshot> find(String code);

    void save(WeightedAccrualSnapshot item);

    boolean remove(String code);

    List<WeightedAccrualSnapshot> list();
}
