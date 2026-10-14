package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps capped policy breach claims by code. */
public interface CappedPolicyBreachClaimStore {
    Optional<CappedPolicyBreachClaim> find(String code);

    void save(CappedPolicyBreachClaim item);

    boolean remove(String code);

    List<CappedPolicyBreachClaim> list();
}
