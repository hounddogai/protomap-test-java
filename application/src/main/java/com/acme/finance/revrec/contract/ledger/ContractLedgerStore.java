package com.acme.finance.revrec.contract.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps contract ledgers by code. */
public interface ContractLedgerStore {
    Optional<ContractLedger> find(String code);

    void save(ContractLedger item);

    boolean remove(String code);

    List<ContractLedger> list();
}
