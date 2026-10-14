package com.acme.finance.credit.collateral.digest;

import java.util.List;
import java.util.Optional;

/** Keeps collateral segments by code. */
public interface CollateralSegmentStore {
    Optional<CollateralSegment> find(String code);

    void save(CollateralSegment item);

    boolean remove(String code);

    List<CollateralSegment> list();
}
