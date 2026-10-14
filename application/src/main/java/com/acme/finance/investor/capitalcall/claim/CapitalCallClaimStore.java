package com.acme.finance.investor.capitalcall.claim;

import java.util.List;
import java.util.Optional;

/** Keeps capital call claims by code. */
public interface CapitalCallClaimStore {
    Optional<CapitalCallClaim> find(String code);

    void save(CapitalCallClaim item);

    boolean remove(String code);

    List<CapitalCallClaim> list();
}
