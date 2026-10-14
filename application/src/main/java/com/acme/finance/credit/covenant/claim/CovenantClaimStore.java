package com.acme.finance.credit.covenant.claim;

import java.util.List;
import java.util.Optional;

/** Keeps covenant claims by code. */
public interface CovenantClaimStore {
    Optional<CovenantClaim> find(String code);

    void save(CovenantClaim item);

    boolean remove(String code);

    List<CovenantClaim> list();
}
