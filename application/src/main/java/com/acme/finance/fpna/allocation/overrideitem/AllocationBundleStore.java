package com.acme.finance.fpna.allocation.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps allocation bundles by code. */
public interface AllocationBundleStore {
    Optional<AllocationBundle> find(String code);

    void save(AllocationBundle item);

    boolean remove(String code);

    List<AllocationBundle> list();
}
