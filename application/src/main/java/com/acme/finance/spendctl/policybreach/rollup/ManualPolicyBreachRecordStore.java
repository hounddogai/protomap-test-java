package com.acme.finance.spendctl.policybreach.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps manual policy breach records by code. */
public interface ManualPolicyBreachRecordStore {
    Optional<ManualPolicyBreachRecord> find(String code);

    void save(ManualPolicyBreachRecord item);

    boolean remove(String code);

    List<ManualPolicyBreachRecord> list();
}
