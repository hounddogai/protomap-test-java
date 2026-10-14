package com.acme.finance.leasing.amortization.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps amortization snapshots by code. */
public interface AmortizationSnapshotStore {
    Optional<AmortizationSnapshot> find(String code);

    void save(AmortizationSnapshot item);

    boolean remove(String code);

    List<AmortizationSnapshot> list();
}
