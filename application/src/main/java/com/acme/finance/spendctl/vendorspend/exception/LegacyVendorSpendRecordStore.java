package com.acme.finance.spendctl.vendorspend.exception;

import java.util.List;
import java.util.Optional;

/** Keeps legacy vendor spend records by code. */
public interface LegacyVendorSpendRecordStore {
    Optional<LegacyVendorSpendRecord> find(String code);

    void save(LegacyVendorSpendRecord item);

    boolean remove(String code);

    List<LegacyVendorSpendRecord> list();
}
