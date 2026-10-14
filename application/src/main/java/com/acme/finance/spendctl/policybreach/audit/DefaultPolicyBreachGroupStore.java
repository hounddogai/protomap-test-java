package com.acme.finance.spendctl.policybreach.audit;

import java.util.List;
import java.util.Optional;

/** Keeps default policy breach groups by code. */
public interface DefaultPolicyBreachGroupStore {
    Optional<DefaultPolicyBreachGroup> find(String code);

    void save(DefaultPolicyBreachGroup item);

    boolean remove(String code);

    List<DefaultPolicyBreachGroup> list();
}
