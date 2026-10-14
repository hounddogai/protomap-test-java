package com.acme.finance.investor.nav.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps nav entries by code. */
public interface NavEntryStore {
    Optional<NavEntry> find(String code);

    void save(NavEntry item);

    boolean remove(String code);

    List<NavEntry> list();
}
