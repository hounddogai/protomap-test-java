package com.acme.finance.leasing.amortization.summary;

import java.util.List;
import java.util.Optional;

/** Keeps batched amortization summaries by code. */
public interface BatchedAmortizationSummaryStore {
    Optional<BatchedAmortizationSummary> find(String code);

    void save(BatchedAmortizationSummary item);

    boolean remove(String code);

    List<BatchedAmortizationSummary> list();
}
