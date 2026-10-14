package com.acme.finance.revrec.deferral.request;

import java.util.List;
import java.util.Optional;

/** Keeps deferral bundles by code. */
public interface DeferralBundleStore {
    Optional<DeferralBundle> find(String code);

    void save(DeferralBundle item);

    boolean remove(String code);

    List<DeferralBundle> list();
}
