package com.acme.finance.investor.allocation.allocationitem;

import java.util.List;
import java.util.Optional;

/** Keeps allocation exceptions by code. */
public interface AllocationExceptionStore {
    Optional<AllocationException> find(String code);

    void save(AllocationException item);

    boolean remove(String code);

    List<AllocationException> list();
}
