package com.acme.finance.investor.nav.tier;

import java.util.List;
import java.util.Optional;

/** Keeps nav baselines by code. */
public interface NavBaselineStore {
    Optional<NavBaseline> find(String code);

    void save(NavBaseline item);

    boolean remove(String code);

    List<NavBaseline> list();
}
