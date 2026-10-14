package com.acme.finance.credit.collateral.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps collateral requests by code. */
public interface CollateralRequestStore {
    Optional<CollateralRequest> find(String code);

    void save(CollateralRequest item);

    boolean remove(String code);

    List<CollateralRequest> list();
}
