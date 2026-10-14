package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card variances by code. */
public interface PurchaseCardVarianceStore {
    Optional<PurchaseCardVariance> find(String code);

    void save(PurchaseCardVariance item);

    boolean remove(String code);

    List<PurchaseCardVariance> list();
}
