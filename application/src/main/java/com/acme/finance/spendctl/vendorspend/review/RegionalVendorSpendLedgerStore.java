package com.acme.finance.spendctl.vendorspend.review;

import java.util.List;
import java.util.Optional;

/** Keeps regional vendor spend ledgers by code. */
public interface RegionalVendorSpendLedgerStore {
    Optional<RegionalVendorSpendLedger> find(String code);

    void save(RegionalVendorSpendLedger item);

    boolean remove(String code);

    List<RegionalVendorSpendLedger> list();
}
