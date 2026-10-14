package com.acme.finance.closeops.accrual.policy;

import java.util.List;
import java.util.Optional;

/** Keeps accrual policies by code. */
public interface AccrualPolicyStore {
    Optional<AccrualPolicy> find(String code);

    void save(AccrualPolicy item);

    boolean remove(String code);

    List<AccrualPolicy> list();
}
