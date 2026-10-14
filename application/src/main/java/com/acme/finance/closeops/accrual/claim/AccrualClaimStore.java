package com.acme.finance.closeops.accrual.claim;

import java.util.List;
import java.util.Optional;

/** Keeps accrual claims by code. */
public interface AccrualClaimStore {
    Optional<AccrualClaim> find(String code);

    void save(AccrualClaim item);

    boolean remove(String code);

    List<AccrualClaim> list();
}
