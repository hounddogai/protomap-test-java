package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.List;
import java.util.Optional;

/** Keeps fallback pool policies by code. */
public interface FallbackPoolPolicyStore {
    Optional<FallbackPoolPolicy> find(String code);

    void save(FallbackPoolPolicy item);

    boolean remove(String code);

    List<FallbackPoolPolicy> list();
}
