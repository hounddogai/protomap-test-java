package com.acme.finance.spendctl.receipt.batch;

import java.util.List;
import java.util.Optional;

/** Keeps lenient receipt variances by code. */
public interface LenientReceiptVarianceStore {
    Optional<LenientReceiptVariance> find(String code);

    void save(LenientReceiptVariance item);

    boolean remove(String code);

    List<LenientReceiptVariance> list();
}
