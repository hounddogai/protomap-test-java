package com.acme.finance.revrec.billing.metric;

import java.util.List;
import java.util.Optional;

/** Keeps regional billing segments by code. */
public interface RegionalBillingSegmentStore {
    Optional<RegionalBillingSegment> find(String code);

    void save(RegionalBillingSegment item);

    boolean remove(String code);

    List<RegionalBillingSegment> list();
}
