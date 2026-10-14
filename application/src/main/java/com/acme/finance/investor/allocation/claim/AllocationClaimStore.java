package com.acme.finance.investor.allocation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps allocation claims by code. */
public interface AllocationClaimStore {
    Optional<AllocationClaim> find(String code);

    void save(AllocationClaim item);

    boolean remove(String code);

    List<AllocationClaim> list();
}
