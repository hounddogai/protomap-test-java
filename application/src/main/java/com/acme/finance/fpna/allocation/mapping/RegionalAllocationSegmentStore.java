package com.acme.finance.fpna.allocation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps regional allocation segments by code. */
public interface RegionalAllocationSegmentStore {
    Optional<RegionalAllocationSegment> find(String code);

    void save(RegionalAllocationSegment item);

    boolean remove(String code);

    List<RegionalAllocationSegment> list();
}
