package com.acme.finance.credit.rating.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps capped rating overrides by code. */
public interface CappedRatingOverrideStore {
    Optional<CappedRatingOverride> find(String code);

    void save(CappedRatingOverride item);

    boolean remove(String code);

    List<CappedRatingOverride> list();
}
