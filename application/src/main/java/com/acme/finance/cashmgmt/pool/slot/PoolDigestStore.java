package com.acme.finance.cashmgmt.pool.slot;

import java.util.List;
import java.util.Optional;

/** Keeps pool digests by code. */
public interface PoolDigestStore {
    Optional<PoolDigest> find(String code);

    void save(PoolDigest item);

    boolean remove(String code);

    List<PoolDigest> list();
}
