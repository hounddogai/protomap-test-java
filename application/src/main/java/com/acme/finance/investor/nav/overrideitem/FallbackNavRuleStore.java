package com.acme.finance.investor.nav.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps fallback nav rules by code. */
public interface FallbackNavRuleStore {
    Optional<FallbackNavRule> find(String code);

    void save(FallbackNavRule item);

    boolean remove(String code);

    List<FallbackNavRule> list();
}
