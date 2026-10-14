package com.acme.finance.investor.fund.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps fund ledgers by code. */
public interface FundLedgerStore {
    Optional<FundLedger> find(String code);

    void save(FundLedger item);

    boolean remove(String code);

    List<FundLedger> list();
}
