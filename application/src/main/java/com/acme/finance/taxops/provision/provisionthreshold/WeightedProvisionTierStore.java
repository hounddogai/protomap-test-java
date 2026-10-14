package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.List;
import java.util.Optional;

/** Keeps weighted provision tiers by code. */
public interface WeightedProvisionTierStore {
    Optional<WeightedProvisionTier> find(String code);

    void save(WeightedProvisionTier item);

    boolean remove(String code);

    List<WeightedProvisionTier> list();
}
