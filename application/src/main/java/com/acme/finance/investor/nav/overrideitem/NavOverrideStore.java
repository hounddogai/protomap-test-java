package com.acme.finance.investor.nav.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps nav overrides by code. */
public interface NavOverrideStore {
    Optional<NavOverride> find(String code);

    void save(NavOverride item);

    boolean remove(String code);

    List<NavOverride> list();
}
