package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price ledgers by code. */
public interface StandalonePriceLedgerStore {
    Optional<StandalonePriceLedger> find(String code);

    void save(StandalonePriceLedger item);

    boolean remove(String code);

    List<StandalonePriceLedger> list();
}
