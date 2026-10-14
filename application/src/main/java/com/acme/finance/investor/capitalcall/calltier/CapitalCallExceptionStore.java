package com.acme.finance.investor.capitalcall.calltier;

import java.util.List;
import java.util.Optional;

/** Keeps capital call exceptions by code. */
public interface CapitalCallExceptionStore {
    Optional<CapitalCallException> find(String code);

    void save(CapitalCallException item);

    boolean remove(String code);

    List<CapitalCallException> list();
}
