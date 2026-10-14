package com.acme.finance.investor.capitalcall.policy;

import java.util.List;
import java.util.Optional;

/** Keeps capital call bundles by code. */
public interface CapitalCallBundleStore {
    Optional<CapitalCallBundle> find(String code);

    void save(CapitalCallBundle item);

    boolean remove(String code);

    List<CapitalCallBundle> list();
}
