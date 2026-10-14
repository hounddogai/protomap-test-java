package com.acme.finance.taxops.withholding.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps withholding ledgers by code. */
public interface WithholdingLedgerStore {
    Optional<WithholdingLedger> find(String code);

    void save(WithholdingLedger item);

    boolean remove(String code);

    List<WithholdingLedger> list();
}
