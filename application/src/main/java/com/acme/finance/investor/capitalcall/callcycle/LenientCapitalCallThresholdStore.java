package com.acme.finance.investor.capitalcall.callcycle;

import java.util.List;
import java.util.Optional;

/** Keeps lenient capital call thresholds by code. */
public interface LenientCapitalCallThresholdStore {
    Optional<LenientCapitalCallThreshold> find(String code);

    void save(LenientCapitalCallThreshold item);

    boolean remove(String code);

    List<LenientCapitalCallThreshold> list();
}
