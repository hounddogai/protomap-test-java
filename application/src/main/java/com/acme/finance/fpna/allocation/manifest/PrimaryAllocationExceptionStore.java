package com.acme.finance.fpna.allocation.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps primary allocation exceptions by code. */
public interface PrimaryAllocationExceptionStore {
    Optional<PrimaryAllocationException> find(String code);

    void save(PrimaryAllocationException item);

    boolean remove(String code);

    List<PrimaryAllocationException> list();
}
