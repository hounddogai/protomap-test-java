package com.acme.finance.revrec.billing.slot;

import java.util.List;
import java.util.Optional;

/** Keeps billing notices by code. */
public interface BillingNoticeStore {
    Optional<BillingNotice> find(String code);

    void save(BillingNotice item);

    boolean remove(String code);

    List<BillingNotice> list();
}
