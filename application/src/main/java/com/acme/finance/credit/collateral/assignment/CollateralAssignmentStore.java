package com.acme.finance.credit.collateral.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps collateral assignments by code. */
public interface CollateralAssignmentStore {
    Optional<CollateralAssignment> find(String code);

    void save(CollateralAssignment item);

    boolean remove(String code);

    List<CollateralAssignment> list();
}
