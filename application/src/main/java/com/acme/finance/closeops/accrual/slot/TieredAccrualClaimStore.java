package com.acme.finance.closeops.accrual.slot;

import java.util.List;
import java.util.Optional;

/** Keeps tiered accrual claims by code. */
public interface TieredAccrualClaimStore {
    Optional<TieredAccrualClaim> find(String code);

    void save(TieredAccrualClaim item);

    boolean remove(String code);

    List<TieredAccrualClaim> list();
}
