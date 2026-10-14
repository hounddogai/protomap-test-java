package com.acme.finance.revrec.billing.metric;

import java.util.List;
import java.util.Optional;

/** Keeps strict billing notices by code. */
public interface StrictBillingNoticeStore {
    Optional<StrictBillingNotice> find(String code);

    void save(StrictBillingNotice item);

    boolean remove(String code);

    List<StrictBillingNotice> list();
}
