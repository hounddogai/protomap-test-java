package com.acme.finance.investor.allocation.window;

import java.util.List;
import java.util.Optional;

/** Keeps allocation targets by code. */
public interface AllocationTargetStore {
    Optional<AllocationTarget> find(String code);

    void save(AllocationTarget item);

    boolean remove(String code);

    List<AllocationTarget> list();
}
