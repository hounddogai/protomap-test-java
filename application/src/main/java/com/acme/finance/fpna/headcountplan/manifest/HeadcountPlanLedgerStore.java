package com.acme.finance.fpna.headcountplan.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan ledgers by code. */
public interface HeadcountPlanLedgerStore {
    Optional<HeadcountPlanLedger> find(String code);

    void save(HeadcountPlanLedger item);

    boolean remove(String code);

    List<HeadcountPlanLedger> list();
}
