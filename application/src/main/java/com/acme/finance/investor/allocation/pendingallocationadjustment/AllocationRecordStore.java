package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.List;
import java.util.Optional;

/** Keeps allocation records by code. */
public interface AllocationRecordStore {
    Optional<AllocationRecord> find(String code);

    void save(AllocationRecord item);

    boolean remove(String code);

    List<AllocationRecord> list();
}
