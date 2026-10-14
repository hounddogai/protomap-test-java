package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal statutory return ledgers by code. */
public interface SeasonalStatutoryReturnLedgerStore {
    Optional<SeasonalStatutoryReturnLedger> find(String code);

    void save(SeasonalStatutoryReturnLedger item);

    boolean remove(String code);

    List<SeasonalStatutoryReturnLedger> list();
}
