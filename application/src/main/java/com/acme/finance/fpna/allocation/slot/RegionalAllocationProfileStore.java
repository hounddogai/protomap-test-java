package com.acme.finance.fpna.allocation.slot;

import java.util.List;
import java.util.Optional;

/** Keeps regional allocation profiles by code. */
public interface RegionalAllocationProfileStore {
    Optional<RegionalAllocationProfile> find(String code);

    void save(RegionalAllocationProfile item);

    boolean remove(String code);

    List<RegionalAllocationProfile> list();
}
