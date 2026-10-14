package com.acme.finance.revrec.billing.budget;

import java.util.List;
import java.util.Optional;

/** Keeps manual billing notices by code. */
public interface ManualBillingNoticeStore {
    Optional<ManualBillingNotice> find(String code);

    void save(ManualBillingNotice item);

    boolean remove(String code);

    List<ManualBillingNotice> list();
}
