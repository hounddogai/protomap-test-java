package com.acme.finance.closeops.periodclose.claim;

import java.util.List;
import java.util.Optional;

/** Keeps period close claims by code. */
public interface PeriodCloseClaimStore {
    Optional<PeriodCloseClaim> find(String code);

    void save(PeriodCloseClaim item);

    boolean remove(String code);

    List<PeriodCloseClaim> list();
}
