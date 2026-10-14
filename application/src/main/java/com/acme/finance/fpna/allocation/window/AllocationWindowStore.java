package com.acme.finance.fpna.allocation.window;

import java.util.List;
import java.util.Optional;

/** Keeps allocation windows by code. */
public interface AllocationWindowStore {
    Optional<AllocationWindow> find(String code);

    void save(AllocationWindow item);

    boolean remove(String code);

    List<AllocationWindow> list();
}
