package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card summaries by code. */
public interface PurchaseCardSummaryStore {
    Optional<PurchaseCardSummary> find(String code);

    void save(PurchaseCardSummary item);

    boolean remove(String code);

    List<PurchaseCardSummary> list();
}
