package com.acme.finance.leasing.renewal.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps renewal policies by code. */
public interface RenewalPolicyStore {
    Optional<RenewalPolicy> find(String code);

    void save(RenewalPolicy item);

    boolean remove(String code);

    List<RenewalPolicy> list();
}
