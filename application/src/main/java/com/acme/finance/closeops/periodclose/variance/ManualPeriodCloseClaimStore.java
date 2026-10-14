package com.acme.finance.closeops.periodclose.variance;

import java.util.List;
import java.util.Optional;

/** Keeps manual period close claims by code. */
public interface ManualPeriodCloseClaimStore {
    Optional<ManualPeriodCloseClaim> find(String code);

    void save(ManualPeriodCloseClaim item);

    boolean remove(String code);

    List<ManualPeriodCloseClaim> list();
}
