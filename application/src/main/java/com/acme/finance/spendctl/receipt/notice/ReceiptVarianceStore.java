package com.acme.finance.spendctl.receipt.notice;

import java.util.List;
import java.util.Optional;

/** Keeps receipt variances by code. */
public interface ReceiptVarianceStore {
    Optional<ReceiptVariance> find(String code);

    void save(ReceiptVariance item);

    boolean remove(String code);

    List<ReceiptVariance> list();
}
