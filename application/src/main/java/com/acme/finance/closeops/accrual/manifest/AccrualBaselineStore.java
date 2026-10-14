package com.acme.finance.closeops.accrual.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps accrual baselines by code. */
public interface AccrualBaselineStore {
    Optional<AccrualBaseline> find(String code);

    void save(AccrualBaseline item);

    boolean remove(String code);

    List<AccrualBaseline> list();
}
