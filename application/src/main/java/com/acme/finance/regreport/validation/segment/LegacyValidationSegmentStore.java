package com.acme.finance.regreport.validation.segment;

import java.util.List;
import java.util.Optional;

/** Keeps legacy validation segments by code. */
public interface LegacyValidationSegmentStore {
    Optional<LegacyValidationSegment> find(String code);

    void save(LegacyValidationSegment item);

    boolean remove(String code);

    List<LegacyValidationSegment> list();
}
