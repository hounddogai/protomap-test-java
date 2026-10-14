package com.acme.finance.investor.capitalcall.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps regional capital call estimates by code. */
public interface RegionalCapitalCallEstimateStore {
    Optional<RegionalCapitalCallEstimate> find(String code);

    void save(RegionalCapitalCallEstimate item);

    boolean remove(String code);

    List<RegionalCapitalCallEstimate> list();
}
