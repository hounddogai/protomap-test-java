package com.acme.finance.leasing.rightofuse.budget;

import java.util.List;
import java.util.Optional;

/** Keeps fallback right of use segments by code. */
public interface FallbackRightOfUseSegmentStore {
    Optional<FallbackRightOfUseSegment> find(String code);

    void save(FallbackRightOfUseSegment item);

    boolean remove(String code);

    List<FallbackRightOfUseSegment> list();
}
