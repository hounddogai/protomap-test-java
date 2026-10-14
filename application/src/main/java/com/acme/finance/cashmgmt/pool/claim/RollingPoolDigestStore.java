package com.acme.finance.cashmgmt.pool.claim;

import java.util.List;
import java.util.Optional;

/** Keeps rolling pool digests by code. */
public interface RollingPoolDigestStore {
    Optional<RollingPoolDigest> find(String code);

    void save(RollingPoolDigest item);

    boolean remove(String code);

    List<RollingPoolDigest> list();
}
