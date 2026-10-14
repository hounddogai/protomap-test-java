package com.acme.finance.investor.fund.batch;

import java.util.List;
import java.util.Optional;

/** Keeps lenient fund batches by code. */
public interface LenientFundBatchStore {
    Optional<LenientFundBatch> find(String code);

    void save(LenientFundBatch item);

    boolean remove(String code);

    List<LenientFundBatch> list();
}
