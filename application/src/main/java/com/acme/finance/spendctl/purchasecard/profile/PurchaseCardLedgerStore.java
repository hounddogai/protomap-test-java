package com.acme.finance.spendctl.purchasecard.profile;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card ledgers by code. */
public interface PurchaseCardLedgerStore {
    Optional<PurchaseCardLedger> find(String code);

    void save(PurchaseCardLedger item);

    boolean remove(String code);

    List<PurchaseCardLedger> list();
}
