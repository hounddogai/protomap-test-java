package com.acme.finance.investor.nav.digest;

import java.util.List;
import java.util.Optional;

/** Keeps nav policies by code. */
public interface NavPolicyStore {
    Optional<NavPolicy> find(String code);

    void save(NavPolicy item);

    boolean remove(String code);

    List<NavPolicy> list();
}
