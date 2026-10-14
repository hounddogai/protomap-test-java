package com.acme.finance.closeops.accrual.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps accrual segments by code. */
public interface AccrualSegmentStore {
    Optional<AccrualSegment> find(String code);

    void save(AccrualSegment item);

    boolean remove(String code);

    List<AccrualSegment> list();
}
