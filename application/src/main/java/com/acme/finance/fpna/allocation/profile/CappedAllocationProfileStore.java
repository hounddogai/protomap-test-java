package com.acme.finance.fpna.allocation.profile;

import java.util.List;
import java.util.Optional;

/** Keeps capped allocation profiles by code. */
public interface CappedAllocationProfileStore {
    Optional<CappedAllocationProfile> find(String code);

    void save(CappedAllocationProfile item);

    boolean remove(String code);

    List<CappedAllocationProfile> list();
}
