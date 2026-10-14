package com.acme.finance.taxops.provision.profile;

import java.util.List;
import java.util.Optional;

/** Keeps provision profiles by code. */
public interface ProvisionProfileStore {
    Optional<ProvisionProfile> find(String code);

    void save(ProvisionProfile item);

    boolean remove(String code);

    List<ProvisionProfile> list();
}
