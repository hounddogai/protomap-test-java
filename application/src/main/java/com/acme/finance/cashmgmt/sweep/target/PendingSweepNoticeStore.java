package com.acme.finance.cashmgmt.sweep.target;

import java.util.List;
import java.util.Optional;

/** Keeps pending sweep notices by code. */
public interface PendingSweepNoticeStore {
    Optional<PendingSweepNotice> find(String code);

    void save(PendingSweepNotice item);

    boolean remove(String code);

    List<PendingSweepNotice> list();
}
