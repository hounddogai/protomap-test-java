package com.acme.finance.investor.capitalcall.policy;

import java.util.List;
import java.util.Optional;

/** Keeps capital call requests by code. */
public interface CapitalCallRequestStore {
    Optional<CapitalCallRequest> find(String code);

    void save(CapitalCallRequest item);

    boolean remove(String code);

    List<CapitalCallRequest> list();
}
