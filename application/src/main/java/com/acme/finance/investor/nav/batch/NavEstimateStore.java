package com.acme.finance.investor.nav.batch;

import java.util.List;
import java.util.Optional;

/** Keeps nav estimates by code. */
public interface NavEstimateStore {
    Optional<NavEstimate> find(String code);

    void save(NavEstimate item);

    boolean remove(String code);

    List<NavEstimate> list();
}
