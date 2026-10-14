package com.acme.finance.closeops.accrual.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps legacy accrual notices by code. */
public interface LegacyAccrualNoticeStore {
    Optional<LegacyAccrualNotice> find(String code);

    void save(LegacyAccrualNotice item);

    boolean remove(String code);

    List<LegacyAccrualNotice> list();
}
