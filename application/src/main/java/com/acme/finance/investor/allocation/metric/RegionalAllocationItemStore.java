package com.acme.finance.investor.allocation.metric;

import java.util.List;
import java.util.Optional;

/** Keeps regional allocation items by code. */
public interface RegionalAllocationItemStore {
    Optional<RegionalAllocationItem> find(String code);

    void save(RegionalAllocationItem item);

    boolean remove(String code);

    List<RegionalAllocationItem> list();
}
