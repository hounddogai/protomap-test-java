package com.acme.finance.fpna.allocation.slot;

import java.util.List;
import java.util.Optional;

/** Keeps lenient allocation bundles by code. */
public interface LenientAllocationBundleStore {
    Optional<LenientAllocationBundle> find(String code);

    void save(LenientAllocationBundle item);

    boolean remove(String code);

    List<LenientAllocationBundle> list();
}
