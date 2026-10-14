package com.acme.finance.fpna.planversion.variance;

import java.util.List;
import java.util.Optional;

/** Keeps plan version ledgers by code. */
public interface PlanVersionLedgerStore {
    Optional<PlanVersionLedger> find(String code);

    void save(PlanVersionLedger item);

    boolean remove(String code);

    List<PlanVersionLedger> list();
}
