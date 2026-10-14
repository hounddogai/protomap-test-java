package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.List;
import java.util.Optional;

/** Keeps regional accrual claims by code. */
public interface RegionalAccrualClaimStore {
    Optional<RegionalAccrualClaim> find(String code);

    void save(RegionalAccrualClaim item);

    boolean remove(String code);

    List<RegionalAccrualClaim> list();
}
