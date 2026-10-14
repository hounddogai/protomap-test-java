package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.List;
import java.util.Optional;

/** Keeps global renewal policies by code. */
public interface GlobalRenewalPolicyStore {
    Optional<GlobalRenewalPolicy> find(String code);

    void save(GlobalRenewalPolicy item);

    boolean remove(String code);

    List<GlobalRenewalPolicy> list();
}
