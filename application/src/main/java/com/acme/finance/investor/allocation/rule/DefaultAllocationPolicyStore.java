package com.acme.finance.investor.allocation.rule;

import java.util.List;
import java.util.Optional;

/** Keeps default allocation policies by code. */
public interface DefaultAllocationPolicyStore {
    Optional<DefaultAllocationPolicy> find(String code);

    void save(DefaultAllocationPolicy item);

    boolean remove(String code);

    List<DefaultAllocationPolicy> list();
}
