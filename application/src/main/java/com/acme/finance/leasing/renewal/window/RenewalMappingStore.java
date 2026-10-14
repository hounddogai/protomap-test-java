package com.acme.finance.leasing.renewal.window;

import java.util.List;
import java.util.Optional;

/** Keeps renewal mappings by code. */
public interface RenewalMappingStore {
    Optional<RenewalMapping> find(String code);

    void save(RenewalMapping item);

    boolean remove(String code);

    List<RenewalMapping> list();
}
