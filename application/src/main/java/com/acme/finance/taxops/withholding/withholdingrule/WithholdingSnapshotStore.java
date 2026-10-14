package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.List;
import java.util.Optional;

/** Keeps withholding snapshots by code. */
public interface WithholdingSnapshotStore {
    Optional<WithholdingSnapshot> find(String code);

    void save(WithholdingSnapshot item);

    boolean remove(String code);

    List<WithholdingSnapshot> list();
}
