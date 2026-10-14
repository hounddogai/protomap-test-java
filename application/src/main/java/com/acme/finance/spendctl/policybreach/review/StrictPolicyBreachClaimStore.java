package com.acme.finance.spendctl.policybreach.review;

import java.util.List;
import java.util.Optional;

/** Keeps strict policy breach claims by code. */
public interface StrictPolicyBreachClaimStore {
    Optional<StrictPolicyBreachClaim> find(String code);

    void save(StrictPolicyBreachClaim item);

    boolean remove(String code);

    List<StrictPolicyBreachClaim> list();
}
