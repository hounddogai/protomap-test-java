package com.acme.finance.credit.creditline.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps credit line segments by code. */
public interface CreditLineSegmentStore {
    Optional<CreditLineSegment> find(String code);

    void save(CreditLineSegment item);

    boolean remove(String code);

    List<CreditLineSegment> list();
}
