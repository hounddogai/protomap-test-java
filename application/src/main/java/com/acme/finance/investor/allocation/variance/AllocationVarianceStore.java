package com.acme.finance.investor.allocation.variance;

import java.util.List;
import java.util.Optional;

/** Keeps allocation variances by code. */
public interface AllocationVarianceStore {
    Optional<AllocationVariance> find(String code);

    void save(AllocationVariance item);

    boolean remove(String code);

    List<AllocationVariance> list();
}
