package com.acme.finance.spendctl.policybreach.audit;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach claims by code. */
public interface PolicyBreachClaimStore {
    Optional<PolicyBreachClaim> find(String code);

    void save(PolicyBreachClaim item);

    boolean remove(String code);

    List<PolicyBreachClaim> list();
}
