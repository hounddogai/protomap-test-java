package com.acme.finance.credit.limitbreach.preference;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach claims by code. */
public interface LimitBreachClaimStore {
    Optional<LimitBreachClaim> find(String code);

    void save(LimitBreachClaim item);

    boolean remove(String code);

    List<LimitBreachClaim> list();
}
