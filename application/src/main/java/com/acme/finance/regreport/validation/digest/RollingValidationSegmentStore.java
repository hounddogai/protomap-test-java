package com.acme.finance.regreport.validation.digest;

import java.util.List;
import java.util.Optional;

/** Keeps rolling validation segments by code. */
public interface RollingValidationSegmentStore {
    Optional<RollingValidationSegment> find(String code);

    void save(RollingValidationSegment item);

    boolean remove(String code);

    List<RollingValidationSegment> list();
}
