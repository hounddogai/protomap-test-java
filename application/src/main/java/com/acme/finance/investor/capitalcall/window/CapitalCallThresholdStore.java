package com.acme.finance.investor.capitalcall.window;

import java.util.List;
import java.util.Optional;

/** Keeps capital call thresholds by code. */
public interface CapitalCallThresholdStore {
    Optional<CapitalCallThreshold> find(String code);

    void save(CapitalCallThreshold item);

    boolean remove(String code);

    List<CapitalCallThreshold> list();
}
