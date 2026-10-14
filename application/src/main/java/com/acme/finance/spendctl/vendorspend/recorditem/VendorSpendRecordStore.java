package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend records by code. */
public interface VendorSpendRecordStore {
    Optional<VendorSpendRecord> find(String code);

    void save(VendorSpendRecord item);

    boolean remove(String code);

    List<VendorSpendRecord> list();
}
