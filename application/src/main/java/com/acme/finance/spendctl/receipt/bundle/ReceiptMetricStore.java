package com.acme.finance.spendctl.receipt.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps receipt metrics by code. */
public interface ReceiptMetricStore {
    Optional<ReceiptMetric> find(String code);

    void save(ReceiptMetric item);

    boolean remove(String code);

    List<ReceiptMetric> list();
}
