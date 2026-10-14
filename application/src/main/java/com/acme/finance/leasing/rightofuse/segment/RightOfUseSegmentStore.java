package com.acme.finance.leasing.rightofuse.segment;

import java.util.List;
import java.util.Optional;

/** Keeps right of use segments by code. */
public interface RightOfUseSegmentStore {
    Optional<RightOfUseSegment> find(String code);

    void save(RightOfUseSegment item);

    boolean remove(String code);

    List<RightOfUseSegment> list();
}
