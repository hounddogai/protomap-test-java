package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.List;
import java.util.Optional;

/** Keeps batched sweep notices by code. */
public interface BatchedSweepNoticeStore {
    Optional<BatchedSweepNotice> find(String code);

    void save(BatchedSweepNotice item);

    boolean remove(String code);

    List<BatchedSweepNotice> list();
}
