package com.acme.finance.revrec.deferral.review;

import java.util.List;
import java.util.Optional;

/** Keeps primary deferral tiers by code. */
public interface PrimaryDeferralTierStore {
    Optional<PrimaryDeferralTier> find(String code);

    void save(PrimaryDeferralTier item);

    boolean remove(String code);

    List<PrimaryDeferralTier> list();
}
