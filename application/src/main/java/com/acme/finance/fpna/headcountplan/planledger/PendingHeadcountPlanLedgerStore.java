package com.acme.finance.fpna.headcountplan.planledger;

import java.util.List;
import java.util.Optional;

/** Keeps pending headcount plan ledgers by code. */
public interface PendingHeadcountPlanLedgerStore {
    Optional<PendingHeadcountPlanLedger> find(String code);

    void save(PendingHeadcountPlanLedger item);

    boolean remove(String code);

    List<PendingHeadcountPlanLedger> list();
}
