package com.acme.finance.investor.allocation.item;

import java.util.List;
import java.util.Optional;

/** Keeps allocation rules by code. */
public interface AllocationRuleStore {
    Optional<AllocationRule> find(String code);

    void save(AllocationRule item);

    boolean remove(String code);

    List<AllocationRule> list();
}
