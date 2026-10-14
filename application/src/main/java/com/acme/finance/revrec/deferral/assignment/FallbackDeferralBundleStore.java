package com.acme.finance.revrec.deferral.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps fallback deferral bundles by code. */
public interface FallbackDeferralBundleStore {
    Optional<FallbackDeferralBundle> find(String code);

    void save(FallbackDeferralBundle item);

    boolean remove(String code);

    List<FallbackDeferralBundle> list();
}
