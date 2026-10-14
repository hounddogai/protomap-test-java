package com.acme.finance.leasing.renewal.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps renewal segments by code. */
public interface RenewalSegmentStore {
    Optional<RenewalSegment> find(String code);

    void save(RenewalSegment item);

    boolean remove(String code);

    List<RenewalSegment> list();
}
