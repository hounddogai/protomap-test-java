package com.acme.finance.credit.creditline.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps pending credit line snapshots by code. */
public interface PendingCreditLineSnapshotStore {
    Optional<PendingCreditLineSnapshot> find(String code);

    void save(PendingCreditLineSnapshot item);

    boolean remove(String code);

    List<PendingCreditLineSnapshot> list();
}
