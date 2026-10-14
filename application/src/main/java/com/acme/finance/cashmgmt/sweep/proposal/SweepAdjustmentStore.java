package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps sweep adjustments by code. */
public interface SweepAdjustmentStore {
    Optional<SweepAdjustment> find(String code);

    void save(SweepAdjustment item);

    boolean remove(String code);

    List<SweepAdjustment> list();
}
