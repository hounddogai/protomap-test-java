package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.List;
import java.util.Optional;

/** Keeps primary consolidation profiles by code. */
public interface PrimaryConsolidationProfileStore {
    Optional<PrimaryConsolidationProfile> find(String code);

    void save(PrimaryConsolidationProfile item);

    boolean remove(String code);

    List<PrimaryConsolidationProfile> list();
}
