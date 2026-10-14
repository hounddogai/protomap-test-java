package com.acme.finance.spendctl.policybreach.window;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach windows by code. */
public interface PolicyBreachWindowStore {
    Optional<PolicyBreachWindow> find(String code);

    void save(PolicyBreachWindow item);

    boolean remove(String code);

    List<PolicyBreachWindow> list();
}
