package com.acme.finance.revrec.billing.target;

import java.util.List;
import java.util.Optional;

/** Keeps default billing snapshots by code. */
public interface DefaultBillingSnapshotStore {
    Optional<DefaultBillingSnapshot> find(String code);

    void save(DefaultBillingSnapshot item);

    boolean remove(String code);

    List<DefaultBillingSnapshot> list();
}
