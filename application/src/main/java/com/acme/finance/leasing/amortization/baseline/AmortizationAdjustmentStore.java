package com.acme.finance.leasing.amortization.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps amortization adjustments by code. */
public interface AmortizationAdjustmentStore {
    Optional<AmortizationAdjustment> find(String code);

    void save(AmortizationAdjustment item);

    boolean remove(String code);

    List<AmortizationAdjustment> list();
}
