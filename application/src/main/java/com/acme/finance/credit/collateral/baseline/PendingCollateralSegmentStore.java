package com.acme.finance.credit.collateral.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps pending collateral segments by code. */
public interface PendingCollateralSegmentStore {
    Optional<PendingCollateralSegment> find(String code);

    void save(PendingCollateralSegment item);

    boolean remove(String code);

    List<PendingCollateralSegment> list();
}
