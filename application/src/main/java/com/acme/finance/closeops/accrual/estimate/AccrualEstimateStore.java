package com.acme.finance.closeops.accrual.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps accrual estimates by code. */
public interface AccrualEstimateStore {
    Optional<AccrualEstimate> find(String code);

    void save(AccrualEstimate item);

    boolean remove(String code);

    List<AccrualEstimate> list();
}
