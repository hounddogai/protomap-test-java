package com.acme.finance.leasing.amortization.summary;

import java.util.List;
import java.util.Optional;

/** Keeps pending amortization adjustments by code. */
public interface PendingAmortizationAdjustmentStore {
    Optional<PendingAmortizationAdjustment> find(String code);

    void save(PendingAmortizationAdjustment item);

    boolean remove(String code);

    List<PendingAmortizationAdjustment> list();
}
