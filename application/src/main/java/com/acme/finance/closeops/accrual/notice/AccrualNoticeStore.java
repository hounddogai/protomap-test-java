package com.acme.finance.closeops.accrual.notice;

import java.util.List;
import java.util.Optional;

/** Keeps accrual notices by code. */
public interface AccrualNoticeStore {
    Optional<AccrualNotice> find(String code);

    void save(AccrualNotice item);

    boolean remove(String code);

    List<AccrualNotice> list();
}
