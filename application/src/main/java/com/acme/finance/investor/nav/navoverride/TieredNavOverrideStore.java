package com.acme.finance.investor.nav.navoverride;

import java.util.List;
import java.util.Optional;

/** Keeps tiered nav overrides by code. */
public interface TieredNavOverrideStore {
    Optional<TieredNavOverride> find(String code);

    void save(TieredNavOverride item);

    boolean remove(String code);

    List<TieredNavOverride> list();
}
