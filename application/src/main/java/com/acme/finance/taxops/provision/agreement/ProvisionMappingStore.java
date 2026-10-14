package com.acme.finance.taxops.provision.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps provision mappings by code. */
public interface ProvisionMappingStore {
    Optional<ProvisionMapping> find(String code);

    void save(ProvisionMapping item);

    boolean remove(String code);

    List<ProvisionMapping> list();
}
