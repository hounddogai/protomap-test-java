package com.acme.finance.revrec.billing.segment;

import java.util.List;
import java.util.Optional;

/** Keeps billing ledgers by code. */
public interface BillingLedgerStore {
    Optional<BillingLedger> find(String code);

    void save(BillingLedger item);

    boolean remove(String code);

    List<BillingLedger> list();
}
