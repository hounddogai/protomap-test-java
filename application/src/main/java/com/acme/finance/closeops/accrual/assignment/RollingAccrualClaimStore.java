package com.acme.finance.closeops.accrual.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps rolling accrual claims by code. */
public interface RollingAccrualClaimStore {
    Optional<RollingAccrualClaim> find(String code);

    void save(RollingAccrualClaim item);

    boolean remove(String code);

    List<RollingAccrualClaim> list();
}
