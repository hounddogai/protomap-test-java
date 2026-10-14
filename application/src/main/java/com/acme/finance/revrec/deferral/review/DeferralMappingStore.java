package com.acme.finance.revrec.deferral.review;

import java.util.List;
import java.util.Optional;

/** Keeps deferral mappings by code. */
public interface DeferralMappingStore {
    Optional<DeferralMapping> find(String code);

    void save(DeferralMapping item);

    boolean remove(String code);

    List<DeferralMapping> list();
}
