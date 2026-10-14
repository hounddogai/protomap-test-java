package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.List;
import java.util.Optional;

/** Keeps amortization batches by code. */
public interface AmortizationBatchStore {
    Optional<AmortizationBatch> find(String code);

    void save(AmortizationBatch item);

    boolean remove(String code);

    List<AmortizationBatch> list();
}
