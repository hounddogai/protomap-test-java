package com.acme.finance.closeops.accrual.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps tiered accrual segments by code. */
public interface TieredAccrualSegmentStore {
    Optional<TieredAccrualSegment> find(String code);

    void save(TieredAccrualSegment item);

    boolean remove(String code);

    List<TieredAccrualSegment> list();
}
