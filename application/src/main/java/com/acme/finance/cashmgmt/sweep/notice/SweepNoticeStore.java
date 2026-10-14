package com.acme.finance.cashmgmt.sweep.notice;

import java.util.List;
import java.util.Optional;

/** Keeps sweep notices by code. */
public interface SweepNoticeStore {
    Optional<SweepNotice> find(String code);

    void save(SweepNotice item);

    boolean remove(String code);

    List<SweepNotice> list();
}
