package com.acme.finance.revrec.billing.segment;

import java.util.List;
import java.util.Optional;

/** Keeps billing segments by code. */
public interface BillingSegmentStore {
    Optional<BillingSegment> find(String code);

    void save(BillingSegment item);

    boolean remove(String code);

    List<BillingSegment> list();
}
