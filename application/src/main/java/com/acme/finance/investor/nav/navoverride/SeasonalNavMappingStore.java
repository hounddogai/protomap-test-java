package com.acme.finance.investor.nav.navoverride;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal nav mappings by code. */
public interface SeasonalNavMappingStore {
    Optional<SeasonalNavMapping> find(String code);

    void save(SeasonalNavMapping item);

    boolean remove(String code);

    List<SeasonalNavMapping> list();
}
