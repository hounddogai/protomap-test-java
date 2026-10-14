package com.acme.finance.investor.capitalcall.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps capital call targets by code. */
public interface CapitalCallTargetStore {
    Optional<CapitalCallTarget> find(String code);

    void save(CapitalCallTarget item);

    boolean remove(String code);

    List<CapitalCallTarget> list();
}
