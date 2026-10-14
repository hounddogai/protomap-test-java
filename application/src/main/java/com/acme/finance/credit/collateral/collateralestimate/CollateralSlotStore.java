package com.acme.finance.credit.collateral.collateralestimate;

import java.util.List;
import java.util.Optional;

/** Keeps collateral slots by code. */
public interface CollateralSlotStore {
    Optional<CollateralSlot> find(String code);

    void save(CollateralSlot item);

    boolean remove(String code);

    List<CollateralSlot> list();
}
