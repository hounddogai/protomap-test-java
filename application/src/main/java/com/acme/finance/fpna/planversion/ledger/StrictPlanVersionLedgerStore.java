package com.acme.finance.fpna.planversion.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps strict plan version ledgers by code. */
public interface StrictPlanVersionLedgerStore {
    Optional<StrictPlanVersionLedger> find(String code);

    void save(StrictPlanVersionLedger item);

    boolean remove(String code);

    List<StrictPlanVersionLedger> list();
}
