package com.acme.finance.spendctl.vendorspend.draft;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend summaries by code. */
public interface VendorSpendSummaryStore {
    Optional<VendorSpendSummary> find(String code);

    void save(VendorSpendSummary item);

    boolean remove(String code);

    List<VendorSpendSummary> list();
}
