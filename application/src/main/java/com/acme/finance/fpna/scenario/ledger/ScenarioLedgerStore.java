package com.acme.finance.fpna.scenario.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps scenario ledgers by code. */
public interface ScenarioLedgerStore {
    Optional<ScenarioLedger> find(String code);

    void save(ScenarioLedger item);

    boolean remove(String code);

    List<ScenarioLedger> list();
}
