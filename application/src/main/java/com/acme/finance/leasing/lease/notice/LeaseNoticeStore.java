package com.acme.finance.leasing.lease.notice;

import java.util.List;
import java.util.Optional;

/** Keeps lease notices by code. */
public interface LeaseNoticeStore {
    Optional<LeaseNotice> find(String code);

    void save(LeaseNotice item);

    boolean remove(String code);

    List<LeaseNotice> list();
}
