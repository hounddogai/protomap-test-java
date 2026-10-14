package com.acme.finance.revrec.billing.billingsegment;

import java.util.List;
import java.util.Optional;

/** Keeps strict billing slots by code. */
public interface StrictBillingSlotStore {
    Optional<StrictBillingSlot> find(String code);

    void save(StrictBillingSlot item);

    boolean remove(String code);

    List<StrictBillingSlot> list();
}
