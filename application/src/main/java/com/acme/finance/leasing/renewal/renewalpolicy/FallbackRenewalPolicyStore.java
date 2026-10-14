package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.List;
import java.util.Optional;

/** Keeps fallback renewal policies by code. */
public interface FallbackRenewalPolicyStore {
    Optional<FallbackRenewalPolicy> find(String code);

    void save(FallbackRenewalPolicy item);

    boolean remove(String code);

    List<FallbackRenewalPolicy> list();
}
