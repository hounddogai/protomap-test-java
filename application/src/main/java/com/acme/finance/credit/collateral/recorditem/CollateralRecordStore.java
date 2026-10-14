package com.acme.finance.credit.collateral.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps collateral records by code. */
public interface CollateralRecordStore {
    Optional<CollateralRecord> find(String code);

    void save(CollateralRecord item);

    boolean remove(String code);

    List<CollateralRecord> list();
}
