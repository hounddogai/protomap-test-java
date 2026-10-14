package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.List;
import java.util.Optional;

/** Keeps rolling capital call estimates by code. */
public interface RollingCapitalCallEstimateStore {
    Optional<RollingCapitalCallEstimate> find(String code);

    void save(RollingCapitalCallEstimate item);

    boolean remove(String code);

    List<RollingCapitalCallEstimate> list();
}
