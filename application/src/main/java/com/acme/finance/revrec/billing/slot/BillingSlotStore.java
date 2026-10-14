package com.acme.finance.revrec.billing.slot;

import java.util.List;
import java.util.Optional;

/** Keeps billing slots by code. */
public interface BillingSlotStore {
    Optional<BillingSlot> find(String code);

    void save(BillingSlot item);

    boolean remove(String code);

    List<BillingSlot> list();
}
