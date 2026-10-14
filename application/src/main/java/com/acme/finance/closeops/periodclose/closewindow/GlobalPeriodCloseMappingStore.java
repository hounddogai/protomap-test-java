package com.acme.finance.closeops.periodclose.closewindow;

import java.util.List;
import java.util.Optional;

/** Keeps global period close mappings by code. */
public interface GlobalPeriodCloseMappingStore {
    Optional<GlobalPeriodCloseMapping> find(String code);

    void save(GlobalPeriodCloseMapping item);

    boolean remove(String code);

    List<GlobalPeriodCloseMapping> list();
}
