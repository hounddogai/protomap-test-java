package com.acme.finance.fpna.allocation.request;

import java.util.List;
import java.util.Optional;

/** Keeps primary allocation profiles by code. */
public interface PrimaryAllocationProfileStore {
    Optional<PrimaryAllocationProfile> find(String code);

    void save(PrimaryAllocationProfile item);

    boolean remove(String code);

    List<PrimaryAllocationProfile> list();
}
