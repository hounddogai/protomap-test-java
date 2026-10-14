package com.acme.finance.credit.exposure.exposuresegment;

import java.util.List;
import java.util.Optional;

/** Keeps rolling exposure segments by code. */
public interface RollingExposureSegmentStore {
    Optional<RollingExposureSegment> find(String code);

    void save(RollingExposureSegment item);

    boolean remove(String code);

    List<RollingExposureSegment> list();
}
