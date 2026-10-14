package com.acme.finance.credit.collateral.batch;

import java.util.List;
import java.util.Optional;

/** Keeps manual collateral segments by code. */
public interface ManualCollateralSegmentStore {
    Optional<ManualCollateralSegment> find(String code);

    void save(ManualCollateralSegment item);

    boolean remove(String code);

    List<ManualCollateralSegment> list();
}
