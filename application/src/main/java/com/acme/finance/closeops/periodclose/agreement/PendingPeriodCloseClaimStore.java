package com.acme.finance.closeops.periodclose.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps pending period close claims by code. */
public interface PendingPeriodCloseClaimStore {
    Optional<PendingPeriodCloseClaim> find(String code);

    void save(PendingPeriodCloseClaim item);

    boolean remove(String code);

    List<PendingPeriodCloseClaim> list();
}
