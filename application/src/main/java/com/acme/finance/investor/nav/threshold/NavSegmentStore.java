package com.acme.finance.investor.nav.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps nav segments by code. */
public interface NavSegmentStore {
    Optional<NavSegment> find(String code);

    void save(NavSegment item);

    boolean remove(String code);

    List<NavSegment> list();
}
