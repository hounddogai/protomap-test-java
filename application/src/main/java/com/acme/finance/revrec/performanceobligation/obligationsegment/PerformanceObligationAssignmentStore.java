package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation assignments by code. */
public interface PerformanceObligationAssignmentStore {
    Optional<PerformanceObligationAssignment> find(String code);

    void save(PerformanceObligationAssignment item);

    boolean remove(String code);

    List<PerformanceObligationAssignment> list();
}
