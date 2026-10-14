package com.acme.finance.regreport.validation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps regional validation segments by code. */
public interface RegionalValidationSegmentStore {
    Optional<RegionalValidationSegment> find(String code);

    void save(RegionalValidationSegment item);

    boolean remove(String code);

    List<RegionalValidationSegment> list();
}
