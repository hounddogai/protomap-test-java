package com.acme.finance.investor.allocation.allocationitem;

import java.util.List;
import java.util.Optional;

/** Keeps weighted allocation items by code. */
public interface WeightedAllocationItemStore {
    Optional<WeightedAllocationItem> find(String code);

    void save(WeightedAllocationItem item);

    boolean remove(String code);

    List<WeightedAllocationItem> list();
}
