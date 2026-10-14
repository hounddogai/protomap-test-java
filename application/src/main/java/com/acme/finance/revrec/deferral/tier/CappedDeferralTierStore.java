package com.acme.finance.revrec.deferral.tier;

import java.util.List;
import java.util.Optional;

/** Keeps capped deferral tiers by code. */
public interface CappedDeferralTierStore {
    Optional<CappedDeferralTier> find(String code);

    void save(CappedDeferralTier item);

    boolean remove(String code);

    List<CappedDeferralTier> list();
}
