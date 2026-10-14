package com.acme.finance.spendctl.policybreach.batch;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach entries by code. */
public interface PolicyBreachEntryStore {
    Optional<PolicyBreachEntry> find(String code);

    void save(PolicyBreachEntry item);

    boolean remove(String code);

    List<PolicyBreachEntry> list();
}
