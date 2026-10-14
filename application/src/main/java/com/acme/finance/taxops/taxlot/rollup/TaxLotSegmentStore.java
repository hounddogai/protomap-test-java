package com.acme.finance.taxops.taxlot.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot segments by code. */
public interface TaxLotSegmentStore {
    Optional<TaxLotSegment> find(String code);

    void save(TaxLotSegment item);

    boolean remove(String code);

    List<TaxLotSegment> list();
}
