package com.acme.finance.revrec.deferral.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive deferral mappings by code. */
public interface AdaptiveDeferralMappingStore {
    Optional<AdaptiveDeferralMapping> find(String code);

    void save(AdaptiveDeferralMapping item);

    boolean remove(String code);

    List<AdaptiveDeferralMapping> list();
}
