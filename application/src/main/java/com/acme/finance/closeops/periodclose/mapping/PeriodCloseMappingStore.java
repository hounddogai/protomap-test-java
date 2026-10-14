package com.acme.finance.closeops.periodclose.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps period close mappings by code. */
public interface PeriodCloseMappingStore {
    Optional<PeriodCloseMapping> find(String code);

    void save(PeriodCloseMapping item);

    boolean remove(String code);

    List<PeriodCloseMapping> list();
}
