package com.acme.finance.investor.nav.rule;

import java.util.List;
import java.util.Optional;

/** Keeps nav targets by code. */
public interface NavTargetStore {
    Optional<NavTarget> find(String code);

    void save(NavTarget item);

    boolean remove(String code);

    List<NavTarget> list();
}
