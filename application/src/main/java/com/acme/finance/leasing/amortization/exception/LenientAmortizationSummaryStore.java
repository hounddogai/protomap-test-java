package com.acme.finance.leasing.amortization.exception;

import java.util.List;
import java.util.Optional;

/** Keeps lenient amortization summaries by code. */
public interface LenientAmortizationSummaryStore {
    Optional<LenientAmortizationSummary> find(String code);

    void save(LenientAmortizationSummary item);

    boolean remove(String code);

    List<LenientAmortizationSummary> list();
}
