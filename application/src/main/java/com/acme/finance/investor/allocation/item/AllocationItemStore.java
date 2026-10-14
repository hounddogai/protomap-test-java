package com.acme.finance.investor.allocation.item;

import java.util.List;
import java.util.Optional;

/** Keeps allocation items by code. */
public interface AllocationItemStore {
    Optional<AllocationItem> find(String code);

    void save(AllocationItem item);

    boolean remove(String code);

    List<AllocationItem> list();
}
