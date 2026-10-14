package com.acme.finance.taxops.provision.exception;

import java.util.List;
import java.util.Optional;

/** Keeps tiered provision profiles by code. */
public interface TieredProvisionProfileStore {
    Optional<TieredProvisionProfile> find(String code);

    void save(TieredProvisionProfile item);

    boolean remove(String code);

    List<TieredProvisionProfile> list();
}
