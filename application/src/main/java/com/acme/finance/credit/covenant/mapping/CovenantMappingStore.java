package com.acme.finance.credit.covenant.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps covenant mappings by code. */
public interface CovenantMappingStore {
    Optional<CovenantMapping> find(String code);

    void save(CovenantMapping item);

    boolean remove(String code);

    List<CovenantMapping> list();
}
