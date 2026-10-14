package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return policies by code. */
public interface StatutoryReturnPolicyStore {
    Optional<StatutoryReturnPolicy> find(String code);

    void save(StatutoryReturnPolicy item);

    boolean remove(String code);

    List<StatutoryReturnPolicy> list();
}
