package com.acme.finance.taxops.nexus.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps nexus segments by code. */
public interface NexusSegmentStore {
    Optional<NexusSegment> find(String code);

    void save(NexusSegment item);

    boolean remove(String code);

    List<NexusSegment> list();
}
