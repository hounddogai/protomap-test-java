package com.acme.finance.revrec.deferral.review;

import java.util.List;
import java.util.Optional;

/** Keeps tiered deferral rollups by code. */
public interface TieredDeferralRollupStore {
    Optional<TieredDeferralRollup> find(String code);

    void save(TieredDeferralRollup item);

    boolean remove(String code);

    List<TieredDeferralRollup> list();
}
