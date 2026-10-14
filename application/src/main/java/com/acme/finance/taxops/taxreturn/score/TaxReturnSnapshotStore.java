package com.acme.finance.taxops.taxreturn.score;

import java.util.List;
import java.util.Optional;

/** Keeps tax return snapshots by code. */
public interface TaxReturnSnapshotStore {
    Optional<TaxReturnSnapshot> find(String code);

    void save(TaxReturnSnapshot item);

    boolean remove(String code);

    List<TaxReturnSnapshot> list();
}
