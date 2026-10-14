package com.acme.finance.leasing.amortization.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps weighted amortization snapshots by code. */
public interface WeightedAmortizationSnapshotStore {
    Optional<WeightedAmortizationSnapshot> find(String code);

    void save(WeightedAmortizationSnapshot item);

    boolean remove(String code);

    List<WeightedAmortizationSnapshot> list();
}
