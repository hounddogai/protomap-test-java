package com.acme.finance.taxops.provision.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps provision overrides by code. */
public interface ProvisionOverrideStore {
    Optional<ProvisionOverride> find(String code);

    void save(ProvisionOverride item);

    boolean remove(String code);

    List<ProvisionOverride> list();
}
