package com.acme.finance.closeops.reconciliation.group;

import java.util.List;
import java.util.Optional;

/** Keeps rolling reconciliation segments by code. */
public interface RollingReconciliationSegmentStore {
    Optional<RollingReconciliationSegment> find(String code);

    void save(RollingReconciliationSegment item);

    boolean remove(String code);

    List<RollingReconciliationSegment> list();
}
