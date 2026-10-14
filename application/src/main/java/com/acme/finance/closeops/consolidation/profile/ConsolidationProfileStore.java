package com.acme.finance.closeops.consolidation.profile;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation profiles by code. */
public interface ConsolidationProfileStore {
    Optional<ConsolidationProfile> find(String code);

    void save(ConsolidationProfile item);

    boolean remove(String code);

    List<ConsolidationProfile> list();
}
