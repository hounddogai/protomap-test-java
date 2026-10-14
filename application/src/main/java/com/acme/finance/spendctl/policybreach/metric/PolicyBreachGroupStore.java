package com.acme.finance.spendctl.policybreach.metric;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach groups by code. */
public interface PolicyBreachGroupStore {
    Optional<PolicyBreachGroup> find(String code);

    void save(PolicyBreachGroup item);

    boolean remove(String code);

    List<PolicyBreachGroup> list();
}
