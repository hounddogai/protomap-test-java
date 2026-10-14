package com.acme.finance.investor.nav.preference;

import java.util.List;
import java.util.Optional;

/** Keeps capped nav groups by code. */
public interface CappedNavGroupStore {
    Optional<CappedNavGroup> find(String code);

    void save(CappedNavGroup item);

    boolean remove(String code);

    List<CappedNavGroup> list();
}
