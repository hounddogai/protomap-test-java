package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return segments by code. */
public interface StatutoryReturnSegmentStore {
    Optional<StatutoryReturnSegment> find(String code);

    void save(StatutoryReturnSegment item);

    boolean remove(String code);

    List<StatutoryReturnSegment> list();
}
