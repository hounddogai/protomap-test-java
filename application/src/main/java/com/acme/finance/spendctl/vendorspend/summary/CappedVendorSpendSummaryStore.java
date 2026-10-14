package com.acme.finance.spendctl.vendorspend.summary;

import java.util.List;
import java.util.Optional;

/** Keeps capped vendor spend summaries by code. */
public interface CappedVendorSpendSummaryStore {
    Optional<CappedVendorSpendSummary> find(String code);

    void save(CappedVendorSpendSummary item);

    boolean remove(String code);

    List<CappedVendorSpendSummary> list();
}
