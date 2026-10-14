package com.acme.finance.credit.exposure.segment;

import java.util.List;
import java.util.Optional;

/** Keeps batched exposure segments by code. */
public interface BatchedExposureSegmentStore {
    Optional<BatchedExposureSegment> find(String code);

    void save(BatchedExposureSegment item);

    boolean remove(String code);

    List<BatchedExposureSegment> list();
}
