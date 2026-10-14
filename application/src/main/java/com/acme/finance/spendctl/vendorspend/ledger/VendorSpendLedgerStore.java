package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend ledgers by code. */
public interface VendorSpendLedgerStore {
    Optional<VendorSpendLedger> find(String code);

    void save(VendorSpendLedger item);

    boolean remove(String code);

    List<VendorSpendLedger> list();
}
