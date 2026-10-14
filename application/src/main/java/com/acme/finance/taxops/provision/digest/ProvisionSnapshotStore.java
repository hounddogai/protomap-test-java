package com.acme.finance.taxops.provision.digest;

import java.util.List;
import java.util.Optional;

/** Keeps provision snapshots by code. */
public interface ProvisionSnapshotStore {
    Optional<ProvisionSnapshot> find(String code);

    void save(ProvisionSnapshot item);

    boolean remove(String code);

    List<ProvisionSnapshot> list();
}
