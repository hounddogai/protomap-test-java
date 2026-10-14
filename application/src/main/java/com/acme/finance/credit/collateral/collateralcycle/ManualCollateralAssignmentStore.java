package com.acme.finance.credit.collateral.collateralcycle;

import java.util.List;
import java.util.Optional;

/** Keeps manual collateral assignments by code. */
public interface ManualCollateralAssignmentStore {
    Optional<ManualCollateralAssignment> find(String code);

    void save(ManualCollateralAssignment item);

    boolean remove(String code);

    List<ManualCollateralAssignment> list();
}
