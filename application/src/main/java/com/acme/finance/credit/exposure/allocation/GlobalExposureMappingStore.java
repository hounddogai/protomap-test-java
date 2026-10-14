package com.acme.finance.credit.exposure.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps global exposure mappings by code. */
public interface GlobalExposureMappingStore {
    Optional<GlobalExposureMapping> find(String code);

    void save(GlobalExposureMapping item);

    boolean remove(String code);

    List<GlobalExposureMapping> list();
}
