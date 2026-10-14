package com.acme.finance.spendctl.policybreach.window;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach requests by code. */
public interface PolicyBreachRequestStore {
    Optional<PolicyBreachRequest> find(String code);

    void save(PolicyBreachRequest item);

    boolean remove(String code);

    List<PolicyBreachRequest> list();
}
