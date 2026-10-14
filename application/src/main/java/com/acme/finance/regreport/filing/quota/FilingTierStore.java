package com.acme.finance.regreport.filing.quota;

import java.util.List;
import java.util.Optional;

/** Keeps filing tiers by code. */
public interface FilingTierStore {
    Optional<FilingTier> find(String code);

    void save(FilingTier item);

    boolean remove(String code);

    List<FilingTier> list();
}
