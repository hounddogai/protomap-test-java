package com.acme.finance.taxops.nexus.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps default nexus adjustments by code. */
public interface DefaultNexusAdjustmentStore {
    Optional<DefaultNexusAdjustment> find(String code);

    void save(DefaultNexusAdjustment item);

    boolean remove(String code);

    List<DefaultNexusAdjustment> list();
}
