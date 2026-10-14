package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal elimination ledgers by code. */
public interface SeasonalEliminationLedgerStore {
    Optional<SeasonalEliminationLedger> find(String code);

    void save(SeasonalEliminationLedger item);

    boolean remove(String code);

    List<SeasonalEliminationLedger> list();
}
