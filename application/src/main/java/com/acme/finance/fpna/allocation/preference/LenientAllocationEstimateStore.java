package com.acme.finance.fpna.allocation.preference;

import java.util.List;
import java.util.Optional;

/** Keeps lenient allocation estimates by code. */
public interface LenientAllocationEstimateStore {
    Optional<LenientAllocationEstimate> find(String code);

    void save(LenientAllocationEstimate item);

    boolean remove(String code);

    List<LenientAllocationEstimate> list();
}
