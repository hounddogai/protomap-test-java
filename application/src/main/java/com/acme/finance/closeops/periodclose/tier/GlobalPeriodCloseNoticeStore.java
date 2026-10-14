package com.acme.finance.closeops.periodclose.tier;

import java.util.List;
import java.util.Optional;

/** Keeps global period close notices by code. */
public interface GlobalPeriodCloseNoticeStore {
    Optional<GlobalPeriodCloseNotice> find(String code);

    void save(GlobalPeriodCloseNotice item);

    boolean remove(String code);

    List<GlobalPeriodCloseNotice> list();
}
