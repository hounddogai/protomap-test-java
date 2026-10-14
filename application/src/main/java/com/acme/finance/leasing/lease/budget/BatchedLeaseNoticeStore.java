package com.acme.finance.leasing.lease.budget;

import java.util.List;
import java.util.Optional;

/** Keeps batched lease notices by code. */
public interface BatchedLeaseNoticeStore {
    Optional<BatchedLeaseNotice> find(String code);

    void save(BatchedLeaseNotice item);

    boolean remove(String code);

    List<BatchedLeaseNotice> list();
}
