package com.acme.finance.credit.collateral.batch;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled collateral notices by code. */
public interface ScheduledCollateralNoticeStore {
    Optional<ScheduledCollateralNotice> find(String code);

    void save(ScheduledCollateralNotice item);

    boolean remove(String code);

    List<ScheduledCollateralNotice> list();
}
