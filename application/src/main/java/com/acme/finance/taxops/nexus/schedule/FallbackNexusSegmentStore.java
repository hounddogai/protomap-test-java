package com.acme.finance.taxops.nexus.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps fallback nexus segments by code. */
public interface FallbackNexusSegmentStore {
    Optional<FallbackNexusSegment> find(String code);

    void save(FallbackNexusSegment item);

    boolean remove(String code);

    List<FallbackNexusSegment> list();
}
