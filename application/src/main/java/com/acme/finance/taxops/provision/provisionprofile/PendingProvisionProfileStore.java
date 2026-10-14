package com.acme.finance.taxops.provision.provisionprofile;

import java.util.List;
import java.util.Optional;

/** Keeps pending provision profiles by code. */
public interface PendingProvisionProfileStore {
    Optional<PendingProvisionProfile> find(String code);

    void save(PendingProvisionProfile item);

    boolean remove(String code);

    List<PendingProvisionProfile> list();
}
