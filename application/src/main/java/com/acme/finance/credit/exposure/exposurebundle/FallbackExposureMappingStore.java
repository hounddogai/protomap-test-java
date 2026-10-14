package com.acme.finance.credit.exposure.exposurebundle;

import java.util.List;
import java.util.Optional;

/** Keeps fallback exposure mappings by code. */
public interface FallbackExposureMappingStore {
    Optional<FallbackExposureMapping> find(String code);

    void save(FallbackExposureMapping item);

    boolean remove(String code);

    List<FallbackExposureMapping> list();
}
