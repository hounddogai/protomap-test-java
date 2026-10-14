package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.List;
import java.util.Optional;

/** Keeps amortization ledgers by code. */
public interface AmortizationLedgerStore {
    Optional<AmortizationLedger> find(String code);

    void save(AmortizationLedger item);

    boolean remove(String code);

    List<AmortizationLedger> list();
}
