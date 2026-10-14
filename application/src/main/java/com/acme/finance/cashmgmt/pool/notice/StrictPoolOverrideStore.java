package com.acme.finance.cashmgmt.pool.notice;

import java.util.List;
import java.util.Optional;

/** Keeps strict pool overrides by code. */
public interface StrictPoolOverrideStore {
    Optional<StrictPoolOverride> find(String code);

    void save(StrictPoolOverride item);

    boolean remove(String code);

    List<StrictPoolOverride> list();
}
