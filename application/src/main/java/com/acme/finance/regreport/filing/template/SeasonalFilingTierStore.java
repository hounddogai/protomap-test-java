package com.acme.finance.regreport.filing.template;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal filing tiers by code. */
public interface SeasonalFilingTierStore {
    Optional<SeasonalFilingTier> find(String code);

    void save(SeasonalFilingTier item);

    boolean remove(String code);

    List<SeasonalFilingTier> list();
}
