package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.List;
import java.util.Optional;

/** Keeps primary allocation adjustments by code. */
public interface PrimaryAllocationAdjustmentStore {
    Optional<PrimaryAllocationAdjustment> find(String code);

    void save(PrimaryAllocationAdjustment item);

    boolean remove(String code);

    List<PrimaryAllocationAdjustment> list();
}
