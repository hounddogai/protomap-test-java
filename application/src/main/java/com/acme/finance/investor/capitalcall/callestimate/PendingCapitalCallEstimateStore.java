package com.acme.finance.investor.capitalcall.callestimate;

import java.util.List;
import java.util.Optional;

/** Keeps pending capital call estimates by code. */
public interface PendingCapitalCallEstimateStore {
    Optional<PendingCapitalCallEstimate> find(String code);

    void save(PendingCapitalCallEstimate item);

    boolean remove(String code);

    List<PendingCapitalCallEstimate> list();
}
