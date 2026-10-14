package com.acme.finance.revrec.deferral.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps fallback deferral rollups by code. */
public interface FallbackDeferralRollupStore {
    Optional<FallbackDeferralRollup> find(String code);

    void save(FallbackDeferralRollup item);

    boolean remove(String code);

    List<FallbackDeferralRollup> list();
}
