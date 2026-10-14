package com.acme.finance.closeops.accrual.notice;

import java.util.List;
import java.util.Optional;

/** Keeps accrual adjustments by code. */
public interface AccrualAdjustmentStore {
    Optional<AccrualAdjustment> find(String code);

    void save(AccrualAdjustment item);

    boolean remove(String code);

    List<AccrualAdjustment> list();
}
