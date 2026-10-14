package com.acme.finance.closeops.accrual.policy;

import java.util.List;
import java.util.Optional;

/** Keeps accrual mappings by code. */
public interface AccrualMappingStore {
    Optional<AccrualMapping> find(String code);

    void save(AccrualMapping item);

    boolean remove(String code);

    List<AccrualMapping> list();
}
