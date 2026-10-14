package com.acme.finance.fpna.allocation.preference;

import java.util.List;
import java.util.Optional;

/** Keeps allocation groups by code. */
public interface AllocationGroupStore {
    Optional<AllocationGroup> find(String code);

    void save(AllocationGroup item);

    boolean remove(String code);

    List<AllocationGroup> list();
}
