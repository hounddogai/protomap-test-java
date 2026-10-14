package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach items by code. */
public interface PolicyBreachItemStore {
    Optional<PolicyBreachItem> find(String code);

    void save(PolicyBreachItem item);

    boolean remove(String code);

    List<PolicyBreachItem> list();
}
