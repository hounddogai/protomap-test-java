package com.acme.finance.cashmgmt.pool.audit;

import java.util.List;
import java.util.Optional;

/** Keeps fallback pool groups by code. */
public interface FallbackPoolGroupStore {
    Optional<FallbackPoolGroup> find(String code);

    void save(FallbackPoolGroup item);

    boolean remove(String code);

    List<FallbackPoolGroup> list();
}
