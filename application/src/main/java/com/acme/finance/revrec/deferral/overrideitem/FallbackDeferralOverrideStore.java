package com.acme.finance.revrec.deferral.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps fallback deferral overrides by code. */
public interface FallbackDeferralOverrideStore {
    Optional<FallbackDeferralOverride> find(String code);

    void save(FallbackDeferralOverride item);

    boolean remove(String code);

    List<FallbackDeferralOverride> list();
}
