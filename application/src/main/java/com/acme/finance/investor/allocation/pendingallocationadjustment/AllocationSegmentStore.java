package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.List;
import java.util.Optional;

/** Keeps allocation segments by code. */
public interface AllocationSegmentStore {
    Optional<AllocationSegment> find(String code);

    void save(AllocationSegment item);

    boolean remove(String code);

    List<AllocationSegment> list();
}
