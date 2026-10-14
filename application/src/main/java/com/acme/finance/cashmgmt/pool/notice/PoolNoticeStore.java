package com.acme.finance.cashmgmt.pool.notice;

import java.util.List;
import java.util.Optional;

/** Keeps pool notices by code. */
public interface PoolNoticeStore {
    Optional<PoolNotice> find(String code);

    void save(PoolNotice item);

    boolean remove(String code);

    List<PoolNotice> list();
}
