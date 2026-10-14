package com.acme.finance.credit.creditline.lineassignment;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive credit line mappings by code. */
public interface AdaptiveCreditLineMappingStore {
    Optional<AdaptiveCreditLineMapping> find(String code);

    void save(AdaptiveCreditLineMapping item);

    boolean remove(String code);

    List<AdaptiveCreditLineMapping> list();
}
