package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.List;
import java.util.Optional;

/** Keeps amortization summaries by code. */
public interface AmortizationSummaryStore {
    Optional<AmortizationSummary> find(String code);

    void save(AmortizationSummary item);

    boolean remove(String code);

    List<AmortizationSummary> list();
}
