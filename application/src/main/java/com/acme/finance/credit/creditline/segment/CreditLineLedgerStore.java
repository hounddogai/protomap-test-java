package com.acme.finance.credit.creditline.segment;

import java.util.List;
import java.util.Optional;

/** Keeps credit line ledgers by code. */
public interface CreditLineLedgerStore {
    Optional<CreditLineLedger> find(String code);

    void save(CreditLineLedger item);

    boolean remove(String code);

    List<CreditLineLedger> list();
}
