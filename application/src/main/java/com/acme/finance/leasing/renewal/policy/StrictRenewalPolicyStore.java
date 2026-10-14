package com.acme.finance.leasing.renewal.policy;

import java.util.List;
import java.util.Optional;

/** Keeps strict renewal policies by code. */
public interface StrictRenewalPolicyStore {
    Optional<StrictRenewalPolicy> find(String code);

    void save(StrictRenewalPolicy item);

    boolean remove(String code);

    List<StrictRenewalPolicy> list();
}
