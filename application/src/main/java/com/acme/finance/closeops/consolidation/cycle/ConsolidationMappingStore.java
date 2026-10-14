package com.acme.finance.closeops.consolidation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation mappings by code. */
public interface ConsolidationMappingStore {
    Optional<ConsolidationMapping> find(String code);

    void save(ConsolidationMapping item);

    boolean remove(String code);

    List<ConsolidationMapping> list();
}
