package com.acme.finance.fpna.allocation.request;

import java.util.List;
import java.util.Optional;

/** Keeps allocation requests by code. */
public interface AllocationRequestStore {
    Optional<AllocationRequest> find(String code);

    void save(AllocationRequest item);

    boolean remove(String code);

    List<AllocationRequest> list();
}
