package com.acme.finance.investor.nav.preference;

import java.util.List;
import java.util.Optional;

/** Keeps regional nav policies by code. */
public interface RegionalNavPolicyStore {
    Optional<RegionalNavPolicy> find(String code);

    void save(RegionalNavPolicy item);

    boolean remove(String code);

    List<RegionalNavPolicy> list();
}
