package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps amortization segments by code. */
public interface AmortizationSegmentStore {
    Optional<AmortizationSegment> find(String code);

    void save(AmortizationSegment item);

    boolean remove(String code);

    List<AmortizationSegment> list();
}
