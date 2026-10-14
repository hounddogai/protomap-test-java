package com.acme.finance.fpna.allocation.summary;

import java.util.List;
import java.util.Optional;

/** Keeps rolling allocation summaries by code. */
public interface RollingAllocationSummaryStore {
    Optional<RollingAllocationSummary> find(String code);

    void save(RollingAllocationSummary item);

    boolean remove(String code);

    List<RollingAllocationSummary> list();
}
