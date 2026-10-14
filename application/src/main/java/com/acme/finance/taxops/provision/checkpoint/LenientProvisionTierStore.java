package com.acme.finance.taxops.provision.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps lenient provision tiers by code. */
public interface LenientProvisionTierStore {
    Optional<LenientProvisionTier> find(String code);

    void save(LenientProvisionTier item);

    boolean remove(String code);

    List<LenientProvisionTier> list();
}
