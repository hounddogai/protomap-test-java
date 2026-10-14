package com.acme.finance.investor.nav.navcheckpoint;

import java.util.List;
import java.util.Optional;

/** Keeps nav mappings by code. */
public interface NavMappingStore {
    Optional<NavMapping> find(String code);

    void save(NavMapping item);

    boolean remove(String code);

    List<NavMapping> list();
}
