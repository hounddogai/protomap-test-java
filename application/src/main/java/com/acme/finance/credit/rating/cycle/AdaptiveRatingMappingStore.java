package com.acme.finance.credit.rating.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive rating mappings by code. */
public interface AdaptiveRatingMappingStore {
    Optional<AdaptiveRatingMapping> find(String code);

    void save(AdaptiveRatingMapping item);

    boolean remove(String code);

    List<AdaptiveRatingMapping> list();
}
