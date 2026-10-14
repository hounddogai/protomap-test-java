package com.acme.finance.investor.capitalcall.policy;

import java.util.List;
import java.util.Optional;

/** Keeps capital call policies by code. */
public interface CapitalCallPolicyStore {
    Optional<CapitalCallPolicy> find(String code);

    void save(CapitalCallPolicy item);

    boolean remove(String code);

    List<CapitalCallPolicy> list();
}
