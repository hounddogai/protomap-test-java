package com.acme.finance.revrec.billing.notice;

import java.util.List;
import java.util.Optional;

/** Keeps billing entries by code. */
public interface BillingEntryStore {
    Optional<BillingEntry> find(String code);

    void save(BillingEntry item);

    boolean remove(String code);

    List<BillingEntry> list();
}
