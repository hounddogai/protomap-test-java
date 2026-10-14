package com.acme.finance.taxops.provision.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps provision bundles by code. */
public interface ProvisionBundleStore {
    Optional<ProvisionBundle> find(String code);

    void save(ProvisionBundle item);

    boolean remove(String code);

    List<ProvisionBundle> list();
}
