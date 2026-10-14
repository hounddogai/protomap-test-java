package com.acme.finance.revrec.billing.billingsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps legacy billing snapshots by code. */
public interface LegacyBillingSnapshotStore {
    Optional<LegacyBillingSnapshot> find(String code);

    void save(LegacyBillingSnapshot item);

    boolean remove(String code);

    List<LegacyBillingSnapshot> list();
}
