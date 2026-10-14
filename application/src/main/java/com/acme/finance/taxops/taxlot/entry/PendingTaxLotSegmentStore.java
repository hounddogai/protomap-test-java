package com.acme.finance.taxops.taxlot.entry;

import java.util.List;
import java.util.Optional;

/** Keeps pending tax lot segments by code. */
public interface PendingTaxLotSegmentStore {
    Optional<PendingTaxLotSegment> find(String code);

    void save(PendingTaxLotSegment item);

    boolean remove(String code);

    List<PendingTaxLotSegment> list();
}
