package com.acme.finance.spendctl.receipt.review;

import java.util.List;
import java.util.Optional;

/** Keeps receipt summaries by code. */
public interface ReceiptSummaryStore {
    Optional<ReceiptSummary> find(String code);

    void save(ReceiptSummary item);

    boolean remove(String code);

    List<ReceiptSummary> list();
}
