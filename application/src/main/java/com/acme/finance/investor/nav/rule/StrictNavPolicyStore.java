package com.acme.finance.investor.nav.rule;

import java.util.List;
import java.util.Optional;

/** Keeps strict nav policies by code. */
public interface StrictNavPolicyStore {
    Optional<StrictNavPolicy> find(String code);

    void save(StrictNavPolicy item);

    boolean remove(String code);

    List<StrictNavPolicy> list();
}
