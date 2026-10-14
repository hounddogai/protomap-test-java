package com.acme.finance.fpna.allocation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps allocation mappings by code. */
public interface AllocationMappingStore {
    Optional<AllocationMapping> find(String code);

    void save(AllocationMapping item);

    boolean remove(String code);

    List<AllocationMapping> list();
}
