package com.acme.finance.leasing.lease.notice;

import java.util.List;
import java.util.Optional;

/** Keeps lease overrides by code. */
public interface LeaseOverrideStore {
    Optional<LeaseOverride> find(String code);

    void save(LeaseOverride item);

    boolean remove(String code);

    List<LeaseOverride> list();
}
