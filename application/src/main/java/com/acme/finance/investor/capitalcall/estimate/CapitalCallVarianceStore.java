package com.acme.finance.investor.capitalcall.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps capital call variances by code. */
public interface CapitalCallVarianceStore {
    Optional<CapitalCallVariance> find(String code);

    void save(CapitalCallVariance item);

    boolean remove(String code);

    List<CapitalCallVariance> list();
}
