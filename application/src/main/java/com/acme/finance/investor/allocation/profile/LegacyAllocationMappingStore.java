package com.acme.finance.investor.allocation.profile;

import java.util.List;
import java.util.Optional;

/** Keeps legacy allocation mappings by code. */
public interface LegacyAllocationMappingStore {
    Optional<LegacyAllocationMapping> find(String code);

    void save(LegacyAllocationMapping item);

    boolean remove(String code);

    List<LegacyAllocationMapping> list();
}
