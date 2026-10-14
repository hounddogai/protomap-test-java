package com.acme.finance.taxops.provision.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps provision tiers by code. */
public interface ProvisionTierStore {
    Optional<ProvisionTier> find(String code);

    void save(ProvisionTier item);

    boolean remove(String code);

    List<ProvisionTier> list();
}
