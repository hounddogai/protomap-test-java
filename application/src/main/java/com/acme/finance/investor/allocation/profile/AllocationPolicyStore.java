package com.acme.finance.investor.allocation.profile;

import java.util.List;
import java.util.Optional;

/** Keeps allocation policies by code. */
public interface AllocationPolicyStore {
    Optional<AllocationPolicy> find(String code);

    void save(AllocationPolicy item);

    boolean remove(String code);

    List<AllocationPolicy> list();
}
