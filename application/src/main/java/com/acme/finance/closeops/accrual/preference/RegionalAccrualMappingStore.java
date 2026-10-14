package com.acme.finance.closeops.accrual.preference;

import java.util.List;
import java.util.Optional;

/** Keeps regional accrual mappings by code. */
public interface RegionalAccrualMappingStore {
    Optional<RegionalAccrualMapping> find(String code);

    void save(RegionalAccrualMapping item);

    boolean remove(String code);

    List<RegionalAccrualMapping> list();
}
