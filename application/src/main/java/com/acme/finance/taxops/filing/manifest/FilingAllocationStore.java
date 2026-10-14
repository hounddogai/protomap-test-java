package com.acme.finance.taxops.filing.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps filing allocations by code. */
public interface FilingAllocationStore {
    Optional<FilingAllocation> find(String code);

    void save(FilingAllocation item);

    boolean remove(String code);

    List<FilingAllocation> list();
}
