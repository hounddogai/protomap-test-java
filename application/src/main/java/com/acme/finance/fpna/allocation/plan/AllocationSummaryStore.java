package com.acme.finance.fpna.allocation.plan;

import java.util.List;
import java.util.Optional;

/** Keeps allocation summaries by code. */
public interface AllocationSummaryStore {
    Optional<AllocationSummary> find(String code);

    void save(AllocationSummary item);

    boolean remove(String code);

    List<AllocationSummary> list();
}
