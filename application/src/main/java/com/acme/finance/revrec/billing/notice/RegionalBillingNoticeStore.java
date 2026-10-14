package com.acme.finance.revrec.billing.notice;

import java.util.List;
import java.util.Optional;

/** Keeps regional billing notices by code. */
public interface RegionalBillingNoticeStore {
    Optional<RegionalBillingNotice> find(String code);

    void save(RegionalBillingNotice item);

    boolean remove(String code);

    List<RegionalBillingNotice> list();
}
