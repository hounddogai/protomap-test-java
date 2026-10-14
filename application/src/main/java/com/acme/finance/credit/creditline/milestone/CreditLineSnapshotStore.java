package com.acme.finance.credit.creditline.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps credit line snapshots by code. */
public interface CreditLineSnapshotStore {
    Optional<CreditLineSnapshot> find(String code);

    void save(CreditLineSnapshot item);

    boolean remove(String code);

    List<CreditLineSnapshot> list();
}
