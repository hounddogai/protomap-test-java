package com.acme.finance.investor.nav.digest;

import java.util.List;
import java.util.Optional;

/** Keeps nav groups by code. */
public interface NavGroupStore {
    Optional<NavGroup> find(String code);

    void save(NavGroup item);

    boolean remove(String code);

    List<NavGroup> list();
}
