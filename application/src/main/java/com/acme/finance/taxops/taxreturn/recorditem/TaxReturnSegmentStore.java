package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps tax return segments by code. */
public interface TaxReturnSegmentStore {
    Optional<TaxReturnSegment> find(String code);

    void save(TaxReturnSegment item);

    boolean remove(String code);

    List<TaxReturnSegment> list();
}
