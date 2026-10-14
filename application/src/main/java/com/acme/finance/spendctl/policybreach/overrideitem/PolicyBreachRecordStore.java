package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach records by code. */
public interface PolicyBreachRecordStore {
    Optional<PolicyBreachRecord> find(String code);

    void save(PolicyBreachRecord item);

    boolean remove(String code);

    List<PolicyBreachRecord> list();
}
