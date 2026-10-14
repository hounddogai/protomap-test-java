package com.acme.finance.investor.capitalcall.tier;

import java.util.List;
import java.util.Optional;

/** Keeps capital call estimates by code. */
public interface CapitalCallEstimateStore {
    Optional<CapitalCallEstimate> find(String code);

    void save(CapitalCallEstimate item);

    boolean remove(String code);

    List<CapitalCallEstimate> list();
}
