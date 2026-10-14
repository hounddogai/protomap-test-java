package com.acme.finance.regreport.filing.profile;

import java.util.List;
import java.util.Optional;

/** Keeps manual filing tiers by code. */
public interface ManualFilingTierStore {
    Optional<ManualFilingTier> find(String code);

    void save(ManualFilingTier item);

    boolean remove(String code);

    List<ManualFilingTier> list();
}
