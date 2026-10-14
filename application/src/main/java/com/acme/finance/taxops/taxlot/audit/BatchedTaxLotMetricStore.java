package com.acme.finance.taxops.taxlot.audit;

import java.util.List;
import java.util.Optional;

/** Keeps batched tax lot metrics by code. */
public interface BatchedTaxLotMetricStore {
    Optional<BatchedTaxLotMetric> find(String code);

    void save(BatchedTaxLotMetric item);

    boolean remove(String code);

    List<BatchedTaxLotMetric> list();
}
