package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.List;
import java.util.Optional;

/** Keeps strict policy breach windows by code. */
public interface StrictPolicyBreachWindowStore {
    Optional<StrictPolicyBreachWindow> find(String code);

    void save(StrictPolicyBreachWindow item);

    boolean remove(String code);

    List<StrictPolicyBreachWindow> list();
}
